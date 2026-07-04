package com.chess.console.game;

import com.chess.console.board.Board;
import com.chess.console.board.Position;
import com.chess.console.decorator.*;
import com.chess.console.enums.Color;
import com.chess.console.enums.GameStatus;
import com.chess.console.enums.PieceType;
import com.chess.console.factory.PieceFactory;
import com.chess.console.piece.*;
import com.chess.console.singleton.Logger;
import com.chess.console.state.*;

public class GameEngine {
    private final Board board;
    private final TurnManager turnManager;
    private final PieceFactory pieceFactory;
    private final Logger logger;
    private final MoveValidator validator;
    private GameState currentState;
    private boolean whiteKingMoved;
    private boolean whiteLeftRookMoved;
    private boolean whiteRightRookMoved;
    private boolean blackKingMoved;
    private boolean blackLeftRookMoved;
    private boolean blackRightRookMoved;
    private Position enPassantTarget;

    public GameEngine() {
        this.board = new Board();
        this.turnManager = new TurnManager();
        this.pieceFactory = new PieceFactory();
        this.logger = Logger.getInstance();
        this.validator = new BaseValidator();
        this.validator.linkWith(new BoundaryValidator())
                .linkWith(new TurnValidator())
                .linkWith(new PieceRuleValidator())
                .linkWith(new CheckValidator());
        this.currentState = new WhiteTurnState();
        initializeBoard();
    }

    private void initializeBoard() {
        board.clear();
        for (int col = 0; col < 8; col++) {
            board.placePiece(pieceFactory.createPiece(PieceType.PAWN, Color.WHITE), new Position(6, col));
            board.placePiece(pieceFactory.createPiece(PieceType.PAWN, Color.BLACK), new Position(1, col));
        }

        placeBackRank(7, Color.WHITE);
        placeBackRank(0, Color.BLACK);
        whiteKingMoved = false;
        whiteLeftRookMoved = false;
        whiteRightRookMoved = false;
        blackKingMoved = false;
        blackLeftRookMoved = false;
        blackRightRookMoved = false;
        enPassantTarget = null;
        logger.info("Board initialized.");
    }

    private void placeBackRank(int row, Color color) {
        board.placePiece(pieceFactory.createPiece(PieceType.ROOK, color), new Position(row, 0));
        board.placePiece(pieceFactory.createPiece(PieceType.KNIGHT, color), new Position(row, 1));
        board.placePiece(pieceFactory.createPiece(PieceType.BISHOP, color), new Position(row, 2));
        board.placePiece(pieceFactory.createPiece(PieceType.QUEEN, color), new Position(row, 3));
        board.placePiece(pieceFactory.createPiece(PieceType.KING, color), new Position(row, 4));
        board.placePiece(pieceFactory.createPiece(PieceType.BISHOP, color), new Position(row, 5));
        board.placePiece(pieceFactory.createPiece(PieceType.KNIGHT, color), new Position(row, 6));
        board.placePiece(pieceFactory.createPiece(PieceType.ROOK, color), new Position(row, 7));
    }

    public String processMove(Position from, Position to) {
        return processMove(from, to, null);
    }

    public String processMove(Position from, Position to, PieceType promotionType) {
        Color playerColor = turnManager.getCurrentPlayer();
        String validationResult = validateMove(board, playerColor, from, to, promotionType);
        if (validationResult != null) {
            logger.error(validationResult);
            return validationResult;
        }

        Piece movedPiece = board.getPiece(from);
        if (movedPiece == null) {
            return "No piece at the source square.";
        }

        applyMoveToBoard(board, playerColor, from, to, promotionType);
        updateCastlingRights(movedPiece, from, to);
        updateEnPassantState(movedPiece, from, to);
        turnManager.switchTurn();
        updateGameState();
        logger.info("Move applied.");
        return "Move accepted.";
    }

    public GameStatus getStatus() {
        return currentState.getStatus();
    }

    public void printTurn() {
        currentState.handle();
    }

    public Board getBoard() {
        return board;
    }

    private String validateMove(Board boardState, Color playerColor, Position from, Position to, PieceType promotionType) {
        if (!from.isInsideBoard() || !to.isInsideBoard()) {
            return "Move is outside the board.";
        }
        if (from.equals(to)) {
            return "You must move to a different square.";
        }

        Piece piece = boardState.getPiece(from);
        if (piece == null) {
            return "No piece at the source square.";
        }
        if (piece.getColor() != playerColor) {
            return "That piece does not belong to you.";
        }

        if (isCastlingMove(playerColor, from, to)) {
            return validateCastling(boardState, playerColor, from, to);
        }
        if (isEnPassantMove(boardState, playerColor, from, to)) {
            return validateEnPassant(boardState, playerColor, from, to);
        }
        if (isPromotionMove(piece, from, to)) {
            if (promotionType == null) {
                return null;
            }
            if (!isValidPromotionType(promotionType)) {
                return "Invalid promotion piece.";
            }
            return null;
        }
        return validator.validate(boardState, playerColor, from, to);
    }

    private boolean isPromotionMove(Piece piece, Position from, Position to) {
        return piece.getType() == PieceType.PAWN && (to.row() == 0 || to.row() == 7);
    }

    private boolean isValidPromotionType(PieceType type) {
        return type == PieceType.QUEEN || type == PieceType.ROOK || type == PieceType.BISHOP || type == PieceType.KNIGHT;
    }

    private boolean isCastlingMove(Color playerColor, Position from, Position to) {
        Piece piece = board.getPiece(from);
        if (piece == null || piece.getType() != PieceType.KING || piece.getColor() != playerColor) {
            return false;
        }
        int row = playerColor == Color.WHITE ? 7 : 0;
        if (from.row() != row || from.col() != 4) {
            return false;
        }
        return to.row() == row && (to.col() == 6 || to.col() == 2);
    }

    private String validateCastling(Board boardState, Color playerColor, Position from, Position to) {
        if (playerColor == Color.WHITE && whiteKingMoved) {
            return "White king has already moved.";
        }
        if (playerColor == Color.BLACK && blackKingMoved) {
            return "Black king has already moved.";
        }

        int row = playerColor == Color.WHITE ? 7 : 0;
        int rookCol = to.col() == 6 ? 7 : 0;
        boolean isKingSide = to.col() == 6;
        if (playerColor == Color.WHITE && isKingSide && whiteRightRookMoved) {
            return "White rook has already moved.";
        }
        if (playerColor == Color.WHITE && !isKingSide && whiteLeftRookMoved) {
            return "White rook has already moved.";
        }
        if (playerColor == Color.BLACK && isKingSide && blackRightRookMoved) {
            return "Black rook has already moved.";
        }
        if (playerColor == Color.BLACK && !isKingSide && blackLeftRookMoved) {
            return "Black rook has already moved.";
        }

        Piece rook = boardState.getPiece(new Position(row, rookCol));
        if (rook == null || rook.getType() != PieceType.ROOK || rook.getColor() != playerColor) {
            return "Castling requires a rook on the original square.";
        }

        int step = isKingSide ? 1 : -1;
        for (int col = from.col() + step; col != rookCol; col += step) {
            if (boardState.getPiece(new Position(row, col)) != null) {
                return "Castling path is not clear.";
            }
        }

        if (isInCheck(boardState, playerColor)) {
            return "You cannot castle while in check.";
        }

        for (int col = from.col(); col != to.col(); col += step) {
            Position checkPosition = new Position(row, col + step);
            Board simulation = boardState.copy();
            Piece king = simulation.getPiece(from);
            simulation.removePiece(from);
            simulation.placePiece(king, checkPosition);
            if (isInCheck(simulation, playerColor)) {
                return "You cannot castle through check.";
            }
        }
        return null;
    }

    private boolean isEnPassantMove(Board boardState, Color playerColor, Position from, Position to) {
        Piece piece = boardState.getPiece(from);
        if (piece == null || piece.getType() != PieceType.PAWN) {
            return false;
        }

        if (enPassantTarget == null) {
            return false;
        }

        int direction = playerColor == Color.WHITE ? -1 : 1;
        return to.equals(enPassantTarget) && Math.abs(to.col() - from.col()) == 1 && to.row() - from.row() == direction;
    }

    private String validateEnPassant(Board boardState, Color playerColor, Position from, Position to) {
        if (enPassantTarget == null || !to.equals(enPassantTarget)) {
            return "Invalid en passant move.";
        }
        Position capturedPosition = new Position(from.row(), to.col());
        Piece capturedPiece = boardState.getPiece(capturedPosition);
        if (capturedPiece == null || capturedPiece.getType() != PieceType.PAWN || capturedPiece.getColor() == playerColor) {
            return "There is no capturable pawn for en passant.";
        }
        return null;
    }

    private void applyMoveToBoard(Board boardState, Color playerColor, Position from, Position to, PieceType promotionType) {
        Piece movingPiece = boardState.getPiece(from);
        if (movingPiece == null) {
            return;
        }

        if (isCastlingMove(playerColor, from, to)) {
            int row = playerColor == Color.WHITE ? 7 : 0;
            int rookFromCol = to.col() == 6 ? 7 : 0;
            int rookToCol = to.col() == 6 ? 5 : 3;
            Piece rook = boardState.getPiece(new Position(row, rookFromCol));
            boardState.removePiece(new Position(row, rookFromCol));
            boardState.placePiece(rook, new Position(row, rookToCol));
            boardState.removePiece(from);
            boardState.placePiece(movingPiece, to);
            return;
        }

        if (isEnPassantMove(boardState, playerColor, from, to)) {
            Position capturedPosition = new Position(from.row(), to.col());
            boardState.removePiece(capturedPosition);
            boardState.removePiece(from);
            boardState.placePiece(movingPiece, to);
            return;
        }

        boardState.movePiece(from, to);
        if (movingPiece.getType() == PieceType.PAWN && (to.row() == 0 || to.row() == 7)) {
            PieceType actualPromotionType = promotionType != null ? promotionType : PieceType.QUEEN;
            boardState.removePiece(to);
            boardState.placePiece(pieceFactory.createPiece(actualPromotionType, playerColor), to);
        }
    }

    private void updateCastlingRights(Piece movedPiece, Position from, Position to) {
        if (movedPiece.getType() == PieceType.KING) {
            if (movedPiece.getColor() == Color.WHITE) {
                whiteKingMoved = true;
            } else {
                blackKingMoved = true;
            }
        }
        if (movedPiece.getType() == PieceType.ROOK) {
            if (movedPiece.getColor() == Color.WHITE && from.equals(new Position(7, 0))) {
                whiteLeftRookMoved = true;
            } else if (movedPiece.getColor() == Color.WHITE && from.equals(new Position(7, 7))) {
                whiteRightRookMoved = true;
            } else if (movedPiece.getColor() == Color.BLACK && from.equals(new Position(0, 0))) {
                blackLeftRookMoved = true;
            } else if (movedPiece.getColor() == Color.BLACK && from.equals(new Position(0, 7))) {
                blackRightRookMoved = true;
            }
        }
    }

    private void updateEnPassantState(Piece movedPiece, Position from, Position to) {
        if (movedPiece.getType() == PieceType.PAWN && Math.abs(from.row() - to.row()) == 2) {
            enPassantTarget = new Position((from.row() + to.row()) / 2, from.col());
        } else {
            enPassantTarget = null;
        }
    }

    private void updateGameState() {
        Color sideToMove = turnManager.getCurrentPlayer();
        if (isInCheck(board, sideToMove)) {
            if (!hasLegalMoves(sideToMove)) {
                currentState = new CheckmateState();
            } else {
                currentState = new CheckState();
            }
        } else if (!hasLegalMoves(sideToMove)) {
            currentState = new StalemateState();
        } else {
            currentState = sideToMove == Color.WHITE ? new WhiteTurnState() : new BlackTurnState();
        }
    }

    private boolean hasLegalMoves(Color color) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Position from = new Position(row, col);
                Piece piece = board.getPiece(from);
                if (piece == null || piece.getColor() != color) {
                    continue;
                }
                for (int targetRow = 0; targetRow < 8; targetRow++) {
                    for (int targetCol = 0; targetCol < 8; targetCol++) {
                        Position to = new Position(targetRow, targetCol);
                        if (from.equals(to)) {
                            continue;
                        }
                        if (isMoveLegal(color, from, to)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    private boolean isMoveLegal(Color playerColor, Position from, Position to) {
        String validationResult = validateMove(board, playerColor, from, to, null);
        if (validationResult != null) {
            return false;
        }

        Board simulation = board.copy();
        Piece movingPiece = simulation.getPiece(from);
        if (movingPiece == null || movingPiece.getColor() != playerColor) {
            return false;
        }

        applyMoveToBoard(simulation, playerColor, from, to, null);
        return !isInCheck(simulation, playerColor);
    }

    private boolean isInCheck(Board boardState, Color color) {
        Position kingPosition = findKing(boardState, color);
        if (kingPosition == null) {
            return false;
        }
        return isSquareAttacked(boardState, kingPosition, color.opposite());
    }

    private Position findKing(Board boardState, Color color) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece piece = boardState.getPiece(new Position(row, col));
                if (piece != null && piece.getType() == PieceType.KING && piece.getColor() == color) {
                    return new Position(row, col);
                }
            }
        }
        return null;
    }

    private boolean isSquareAttacked(Board boardState, Position target, Color attackerColor) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Position from = new Position(row, col);
                Piece piece = boardState.getPiece(from);
                if (piece == null || piece.getColor() != attackerColor) {
                    continue;
                }
                if (canAttack(boardState, piece, from, target)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean canAttack(Board boardState, Piece piece, Position from, Position target) {
        switch (piece.getType()) {
            case PAWN -> {
                int direction = piece.getColor() == Color.WHITE ? -1 : 1;
                return Math.abs(target.col() - from.col()) == 1 && target.row() - from.row() == direction;
            }
            case ROOK -> {
                if (from.row() != target.row() && from.col() != target.col()) {
                    return false;
                }
                int rowStep = Integer.compare(target.row() - from.row(), 0);
                int colStep = Integer.compare(target.col() - from.col(), 0);
                Position current = new Position(from.row() + rowStep, from.col() + colStep);
                while (!current.equals(target)) {
                    if (boardState.getPiece(current) != null) {
                        return false;
                    }
                    current = new Position(current.row() + rowStep, current.col() + colStep);
                }
                return true;
            }
            case BISHOP -> {
                if (Math.abs(target.row() - from.row()) != Math.abs(target.col() - from.col())) {
                    return false;
                }
                int rowStep = Integer.compare(target.row() - from.row(), 0);
                int colStep = Integer.compare(target.col() - from.col(), 0);
                Position current = new Position(from.row() + rowStep, from.col() + colStep);
                while (!current.equals(target)) {
                    if (boardState.getPiece(current) != null) {
                        return false;
                    }
                    current = new Position(current.row() + rowStep, current.col() + colStep);
                }
                return true;
            }
            case KNIGHT -> {
                int rowDifference = Math.abs(target.row() - from.row());
                int colDifference = Math.abs(target.col() - from.col());
                return (rowDifference == 2 && colDifference == 1) || (rowDifference == 1 && colDifference == 2);
            }
            case QUEEN -> {
                return canAttack(boardState, new Rook(piece.getColor()), from, target)
                        || canAttack(boardState, new Bishop(piece.getColor()), from, target);
            }
            case KING -> {
                int rowDifference = Math.abs(target.row() - from.row());
                int colDifference = Math.abs(target.col() - from.col());
                return rowDifference <= 1 && colDifference <= 1 && !(rowDifference == 0 && colDifference == 0);
            }
            default -> {
                return false;
            }
        }
    }
}

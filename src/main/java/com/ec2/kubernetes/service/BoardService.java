package com.ec2.kubernetes.service;

import com.ec2.kubernetes.entity.Board;
import com.ec2.kubernetes.repository.BoardRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class BoardService {
    private BoardRepository boardRepository;

    public BoardService(BoardRepository boardRepository) {
        this.boardRepository = boardRepository;
    }

    public List<Board> getBoards() {
        return boardRepository.findAll();
    }

    public Board writeBoard(Board board) {
        return boardRepository.save(board);
    }
}

package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.BoardDto;
import com.example.demo.mapper.BoardMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BoardService {
	private final BoardMapper boardMapper;
	
	public void wirte(BoardDto board) {
		boardMapper.insertBoard(board);
	}
	
	public List<BoardDto> list(){
		return boardMapper.findAll();
	}
	
	public BoardDto findById(Long id) {
		return boardMapper.findById(id);
	};
	
	public void update(BoardDto board) { boardMapper.updateBoard(board); }
	public void delete(Long id) { boardMapper.deleteBoard(id); }

}

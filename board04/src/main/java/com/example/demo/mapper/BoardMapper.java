package com.example.demo.mapper;

import org.apache.ibatis.annotations.Mapper;
import com.example.demo.dto.BoardDto;
import java.util.List;

@Mapper
public interface BoardMapper {
    void insertBoard(BoardDto board);
    List<BoardDto> findAll();
    BoardDto findById(Long id);
    void updateBoard(BoardDto board);
    void deleteBoard(Long id);
}
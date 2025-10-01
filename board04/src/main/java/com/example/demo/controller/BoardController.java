package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.dto.BoardDto;
import com.example.demo.dto.UserDto;
import com.example.demo.service.BoardService;

import jakarta.servlet.http.HttpSession;


@Controller
@RequestMapping("/board")
public class BoardController {
	
	@Autowired
	private BoardService boardService;
	//게시판 목록
	@GetMapping("/list")
	public String list(Model model) {
		model.addAttribute("boards", boardService.list());
		return "list";
	}
	
	@GetMapping("/write")
	public String writePage() {
		return "write";
	}
	
	@PostMapping("/write")
	public String write(BoardDto boarddto, HttpSession session) {
		UserDto user = (UserDto)session.getAttribute("loginUser");
		boarddto.setWriter(user.getUsername());
		boardService.wirte(boarddto);
		return "redirect:/board/list";
	}
	
	@GetMapping("/detail/{id}")
	public String detail(@PathVariable("id") Long id, Model model) {
	    BoardDto board = boardService.findById(id);
	    model.addAttribute("board", board);
	    return "detail";
	}
	
	
	@GetMapping("/edit/{id}")
	public String editForm(@PathVariable("id") Long id, HttpSession session, Model model) {
	    BoardDto boardDto = boardService.findById(id);
	    UserDto loginUser = (UserDto) session.getAttribute("loginUser");
	    if (loginUser == null || !loginUser.getUsername().equals(boardDto.getWriter())) {
	        return "redirect:/board/list";
	    }
	    model.addAttribute("board", boardDto); 
	    return "edit";
	}
	
	// 수정
	@PostMapping("/update")
	public String update(BoardDto form, HttpSession session) {
	    UserDto loginUser = (UserDto) session.getAttribute("loginUser");
	    if (loginUser == null) {
	        return "redirect:/"; 
	    }

	    BoardDto origin = boardService.findById(form.getId());
	    if (origin == null) {
	        return "redirect:/board/list"; // 없는 글이면 목록으로
	    }

	    if (!loginUser.getUsername().equals(origin.getWriter())) {
	        return "redirect:/board/list"; // 권한 없음
	    }

	    origin.setTitle(form.getTitle());
	    origin.setContent(form.getContent());
	    boardService.update(origin);

	    return "redirect:/board/detail/" + origin.getId();
	}

    // 삭제
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id, HttpSession session) {
        BoardDto board = boardService.findById(id);
        UserDto loginUser = (UserDto) session.getAttribute("loginUser");
        if (loginUser == null || !loginUser.getUsername().equals(board.getWriter())) {
            return "redirect:/board/list";
        }
        boardService.delete(id);
        return "redirect:/board/list";
    }
}

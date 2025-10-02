package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import utils.FileUtil;
import utils.JSFunction;

import java.io.IOException;

import dao.MVCBoardDAO;
import dto.MVCBoardDTO;

/**
 * Servlet implementation class EditController
 */
@WebServlet("/edit.do")
@MultipartConfig(maxFileSize = 1024 * 1024 * 5, maxRequestSize = 1024 * 1024 * 10)
public class EditController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public EditController() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		// response.getWriter().append("Served at: ").append(request.getContextPath());

		int idx = Integer.parseInt(request.getParameter("idx"));
		MVCBoardDAO dao = new MVCBoardDAO();
		MVCBoardDTO board = dao.getBoard(idx);
		dao.close();

		request.setAttribute("board", board);
		request.getRequestDispatcher("/mvcboard/Edit.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		// doGet(request, response);

		// ============= 1. 파일 업로드 처리 =============
		// 파일 저장할 물리적 경로
		String saveDirectory = getServletContext().getRealPath("/Uploads");
		
		// 파일 업로드
		String originalFileName = "";
		try {
			originalFileName = FileUtil.uploadFile(request, saveDirectory);
		} catch (Exception e) {
			JSFunction.alertBack(response, "파일 업로드 오류입니다.");
			e.printStackTrace();
		}
		
		// ============= 2. 파일 업로드 외 처리 =============
		int idx = Integer.parseInt(request.getParameter("idx"));
		String name = request.getParameter("name");
		String title = request.getParameter("title");
		String content = request.getParameter("content");
		String prevOfile = request.getParameter("prevOfile");
		String prevSfile = request.getParameter("prevSfile");
		
		// 비밀번호는 세션에서 가져옴
		HttpSession session = request.getSession();
		String pass = session.getAttribute("pass").toString();
		
		MVCBoardDTO board = new MVCBoardDTO();
		board.setIdx(idx);
		board.setName(name);
		board.setTitle(title);
		board.setContent(content);
		board.setPass(pass);
		
		// 새로운 첨부파일이 있는 경우
		if(originalFileName != "") {
			String saveFileName = FileUtil.renameFile(saveDirectory, originalFileName);
			board.setOfile(originalFileName);
			board.setSfile(saveFileName);
			// 기존 파일 삭제
			FileUtil.deleteFile(request, saveDirectory, prevSfile);
		}
		// 첨부파일 변경이 없는 경우 
		else {
			// 기존 이름 유지
			board.setOfile(prevOfile);
			board.setSfile(prevSfile);
		}
		
		MVCBoardDAO dao = new MVCBoardDAO();
		int result = dao.updatePost(board);
		dao.close();
		
		if(result == 1) {
			session.removeAttribute("pass");
			response.sendRedirect("./view.do?idx=" + idx);
		} else {
			JSFunction.alertLocation(response, "비밀번호를 다시 확인해 주세요.", "./view.do?idx=" + idx);
		}
		
	}

}

package controller;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import dao.MVCBoardDAO;
import dto.MVCBoardDTO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ViewController
 */
@WebServlet("/view.do")
public class ViewController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ViewController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// response.getWriter().append("Served at: ").append(request.getContextPath());
		
		// 게시물 불러오기
		int idx = Integer.parseInt(request.getParameter("idx"));		
		MVCBoardDAO dao = new MVCBoardDAO();
		dao.updateVisitcount(idx); // 조회수 증가
		MVCBoardDTO board = dao.getBoard(idx);
		dao.close();
		
		// 줄바꿈 처리
		board.setContent(board.getContent().replace("\r\n", "<br>"));
		
		// 첨부파일 확장자 추출 및 이미지 타입 확인
		// 이미지일 경우에만 보여줌
		String ext = null;
		String fileName = board.getSfile();
		if(fileName!=null) {
			ext = fileName.substring(fileName.lastIndexOf(".") + 1);
		}
		String[] mimeStr = {"png", "jpg", "gif"};
		List<String> mimeList = Arrays.asList(mimeStr);
		boolean isImage = false;
		if(mimeList.contains(ext)) {
			isImage = true;
		}
		
		request.setAttribute("isImage", isImage);
		request.setAttribute("board", board);
		request.getRequestDispatcher("/mvcboard/View.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

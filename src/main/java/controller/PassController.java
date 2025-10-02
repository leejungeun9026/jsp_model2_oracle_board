package controller;

import java.io.IOException;

import dao.MVCBoardDAO;
import dto.MVCBoardDTO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import utils.FileUtil;
import utils.JSFunction;

/**
 * Servlet implementation class PassController
 */
@WebServlet("/pass.do")
public class PassController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public PassController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// response.getWriter().append("Served at: ").append(request.getContextPath());
		request.setAttribute("mode", request.getParameter("mode"));
		request.getRequestDispatcher("/mvcboard/Pass.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// doGet(request, response);
		
		int idx = Integer.parseInt(request.getParameter("idx"));
		String mode = request.getParameter("mode");
		String pass = request.getParameter("pass");
		
		// 비밀번호 검증
		MVCBoardDAO dao = new MVCBoardDAO();
		boolean confirmed = dao.confirmedPassword(pass, idx);
		dao.close();
		
		// 비밀번호 일치 시 
		if(confirmed) {
			if(mode.equals("edit")) {
				// 수정 폼 이동
				HttpSession session = request.getSession();
				session.setAttribute("pass", pass);
				response.sendRedirect("./edit.do?idx=" + idx);
			} else if (mode.equals("delete")) {
				// 삭제 처리
				dao = new MVCBoardDAO();
				MVCBoardDTO board = dao.getBoard(idx);
				int result = dao.deletePost(idx);
				dao.close();
				
				if(result == 1) {
					// 게시글 삭제 시 첨부파일도 삭제하기
					String saveDirectory = getServletContext().getRealPath("/Uploads");
					String sFile = board.getSfile();
					FileUtil.deleteFile(request, saveDirectory, sFile);
				}
				JSFunction.alertLocation(response, "삭제가 완료됐습니다.", "./list.do");
			}
		} else {
			JSFunction.alertBack(response, "비밀번호가 일치하지 않습니다");
		}
		
	}

}

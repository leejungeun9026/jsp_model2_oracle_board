package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import utils.FileUtil;
import utils.JSFunction;

import java.io.IOException;

import dao.MVCBoardDAO;
import dto.MVCBoardDTO;

/**
 * Servlet implementation class WriteController
 */
@WebServlet("/write.do")
@MultipartConfig(
	maxFileSize = 1024 * 1024 * 5,
	maxRequestSize = 1024 * 1024 * 10
)
public class WriteController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public WriteController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// response.getWriter().append("Served at: ").append(request.getContextPath());
		request.getRequestDispatcher("/mvcboard/Write.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		// doGet(request, response);
		
		// 파일 저장할 물리적 경로
		String saveDirectory = getServletContext().getRealPath("/Uploads");
		// 오리지날 파일명으로 저장하기
		String originalFileName = "";
		try {
			originalFileName = FileUtil.uploadFile(request, saveDirectory);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			JSFunction.alertLocation(response, "파일 업로드 오류입니다.", "./write.do");
		}
		
		MVCBoardDTO b = new MVCBoardDTO();
		b.setName(request.getParameter("name"));
		b.setTitle(request.getParameter("title"));
		b.setContent(request.getParameter("content"));
		b.setPass(request.getParameter("pass"));
		if(originalFileName != "") {
			String savedFileName = FileUtil.renameFile(saveDirectory, originalFileName);
			b.setOfile(originalFileName);
			b.setSfile(savedFileName);
		}		
		MVCBoardDAO dao = new MVCBoardDAO();
		
		int result = dao.insertWrite(b);
		dao.close();
		
		if(result == 1) {
			response.sendRedirect("./list.do");
		} else {
			JSFunction.alertLocation(response, "글쓰기 실패", "./write.do");
		}
	}
}

package utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.UUID;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

public class FileUtil {
	public static String uploadFile(HttpServletRequest req, String sDirectory) throws ServletException, IOException {
		// getPart(String name) : form 안의 특정 name을 가진 Part를 1개 가져옴
		Part part = req.getPart("ofile");

		// Part 객체의 헤더는 HTTP 요청에 담긴 메타데이터
		// 파일 업로드 시 Content-Disposition에 name, filename이 들어있음
		// 예) partHeader = form=data; name="ofile"; filename="파일명.jpg"
		String partHeader = part.getHeader("content-disposition");

		// 헤더 내용에서 파일명(filename에 있는 값만 추출하기)
		String[] phArr = partHeader.split("filename=");
		String originalFileName = phArr[1].trim().replace("\"", "");

		if (!originalFileName.isEmpty()) {
			part.write(sDirectory + File.separator + originalFileName);
			// File.separator : 운영체제별로 디렉토리 구분자(/, \)가 다르므로 os에 맞는 구분자를 자동으로 넣어줌
		}
		return originalFileName;
	}

	public static String renameFile(String sDirectory, String fileName) {
		// 원본 파일에서 확장자 추출
		// String ext = fileName.substring(fileName.lastIndexOf("."));
		// 현재 날짜_시간 문자열 생성
		// String now = new SimpleDateFormat("yyyyMMdd_HmsS").format(new Date());
		// 새로운 파일명 생성
		//String newFileName = now + ext;

		// UUID만들기
		int idx = fileName.lastIndexOf(".");
		String ext = fileName.substring(idx); // .jpg
		String nName = fileName.substring(0, idx); // 확장자 앞까지
		String uuidStr = UUID.randomUUID().toString();
		String newFileName = nName + "_" + uuidStr + ext;
		
		// 원본파일과 새로운파일 객체 생성 후 파일명 변경
		File oldFile = new File(sDirectory + File.separator + fileName);
		File newFile = new File(sDirectory + File.separator + newFileName);
		oldFile.renameTo(newFile);

		return newFileName;
	}

	public static ArrayList<String> multipleFile(HttpServletRequest req, String sDirectory)
			throws ServletException, IOException {
		// 원본 파일명을 여러개 저장하기 위한 ArrayList 생성
		ArrayList<String> listFileName = new ArrayList<>();

		// Part타입을 여러개 받아 Collection으로 저장
		Collection<Part> parts = req.getParts();

		for (Part part : parts) {
			// file을 받는 input이 아니면 저장할 필요 없으므로 건너뜀
			if (!part.getName().equals("ofile")) {
				continue;
			}
			String partHeader = part.getHeader("content-disposition");

			// 헤더 내용에서 파일명(filename에 있는 값만 추출하기)
			String[] phArr = partHeader.split("filename=");
			String originalFileName = phArr[1].trim().replace("\"", "");

			if (!originalFileName.isEmpty()) {
				part.write(sDirectory + File.separator + originalFileName);
				// File.separator : 운영체제별로 디렉토리 구분자(/, \)가 다르므로 os에 맞는 구분자를 자동으로 넣어줌
			}
			listFileName.add(originalFileName);
		}

		return listFileName;
	}

	public static void download(HttpServletRequest req, HttpServletResponse res, String sDirectory, String sFileName,
			String oFileName) {
		try {
			// 파일을 찾아서 입력 스트림 생성
			File file = new File(sDirectory, sFileName);
			InputStream inStream = new FileInputStream(file);

			// 한글 파일명 깨짐 방지
			String client = req.getHeader("User-Agent");
			if (client.indexOf("WOW64") == -1) {
				oFileName = new String(oFileName.getBytes("UTF-8"), "ISO-8859-1");
			} else {
				oFileName = new String(oFileName.getBytes("KSC5601"), "ISO-8859-1");
			}

			// 파일 다운로드용 응답헤더 설정
			res.reset();
			res.setContentType("application/octet-stream");
			res.setHeader("Content-Disposition", "attachment; filename=\"" + oFileName + "\"");
			res.setHeader("Content-Length", "" + file.length());

			// response 내장객체로부터 새로운 출력 스트림 생성
			OutputStream outStream = res.getOutputStream();

			// 출력 스트림에 파일 내용 출력
			byte b[] = new byte[(int) file.length()];
			int readBuffer = 0;
			while ((readBuffer = inStream.read(b)) > 0) {
				outStream.write(b, 0, readBuffer);
			}

			inStream.close();
			outStream.close();

		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
	
	public static void deleteFile(HttpServletRequest req, String sDirectory, String fileName) {
		File file = new File(sDirectory + File.separator + fileName);
		// 경로에 파일이 존재 하면
		if(file.exists()) {
			// 파일 삭제
			file.delete();
			System.out.println("첨부파일 삭제 완료");
		}
	}
	
}

<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<body>
	<h2>파일 첨부형 게시판 - 글 수정(Edit)</h2>
	<script>
		function validateForm(form) {
			if (form.title.value == "") {
				alert("제목을 입력하세요.")
				return false
			} else if (form.content.value == "") {
				alert("내용을 입력하세요.")
				return false
			} else if (form.pass.value == "") {
				alert("비밀번호를 입력하세요.")
				return false
			}
		}
	</script>
	<form name="editFrm" method="post" action="./edit.do"
		enctype="multipart/form-data" onsubmit="return validateForm(this)">
		<input type="hidden" name="idx" value="${ board.idx }">
		<input type="hidden" name="prevOfile" value="${ board.ofile }">
		<input type="hidden" name="prevSfile" value="${ board.sfile }">
		<table border="1" width="90%">
			<tr>
				<td>작성자</td>
				<td><input type="text" name="name" value="${ board.name }"
					readonly></td>
			</tr>
			<tr>
				<td>제목</td>
				<td><input type="text" name="title" value="${ board.title }"
					style="width: 90%;"></td>
			</tr>
			<tr>
				<td>내용</td>
				<td><textarea name="content"
						style="width: 90%; height: 100px;">${ board.content }</textarea></td>
			</tr>
			<tr>
				<td>첨부파일</td>
				<td>
					<input type="file" name="ofile" >${ board.ofile }
				</td>
			</tr>
			<tr>
				<td colspan="2" align="center">
					<button type="submit">작성 완료</button>
					<button type="reset">다시 쓰기</button>
					<button type="button" onclick="location.href='list.do'">목록
						바로가기</button>
				</td>
			</tr>
		</table>
	</form>
</body>
</html>
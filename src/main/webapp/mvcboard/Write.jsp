<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>파일 첨부형 게시판 - 글 작성(Write)</h2>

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
	<form name="writefrm" method="post" action="./write.do"
		enctype="multipart/form-data" onsubmit="return validateForm(this)">
		<table border="1" width="90%">
			<tr>
				<td>작성자</td>
				<td><input type="text" name="name"></td>
			</tr>
			<tr>
				<td>제목</td>
				<td><input type="text" name="title" style="width: 90%;"></td>
			</tr>
			<tr>
				<td>내용</td>
				<td><textarea name="content"
						style="width: 100%; height: 100px;"></textarea></td>
			</tr>
			<tr>
				<td>첨부파일</td>
				<td><input type="file" name="ofile"></td>
			</tr>
			<tr>
				<td>비밀번호</td>
				<td><input type="password" name="pass"></td>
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
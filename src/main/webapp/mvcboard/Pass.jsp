<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>파일 첨부형 게시판 - 비밀번호 확인(Pass)</h2>
	<script>
		function validateForm(form) {
			if(form.pass.value == "") {
				alert("비밀번호를 입력해 주세요.");
				form.pass.focus();
				return false
			}
		}
	</script>
	<form method="post" action="./pass.do" name="passchk" onsubmit="return validateForm(this)">
		<input type="hidden" name="idx" value="${ param.idx }">
		<input type="hidden" name="mode" value="${ mode }">
		<table border="1" width="90%">
			<tr>
				<td>비밀번호</td>
				<td><input type="password" name="pass"></td>
			</tr>
			<tr>
				<td colspan="2" align="center">
					<button type="submit">비밀번호 입력 완료</button>
					<button type="reset">다시 입력</button>
					<button type="button" onclick="history.back()">돌아가기</button>
				</td>
			</tr>
		</table>
	</form>
</body>
</html>
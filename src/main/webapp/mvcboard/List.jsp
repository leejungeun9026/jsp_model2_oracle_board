<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2>파일 첨부형 게시판 - 목록보기(List)</h2>

	<form method="get">
		<table border="1" width="90%">
			<tr>
				<td align="center">
					<select name="searchField">
						<option value="all" ${ search.searchField eq "all" ? "selected" : "" }>제목+내용</option>
						<option value="title" ${ search.searchField eq "title" ? "selected" : "" }>제목</option>
						<option value="content" ${ search.searchField eq "content" ? "selected" : "" }>내용</option>
					</select>
					<input type="text" name="searchWord" value="${ search.searchWord }">
					<input type="submit" value="검색">
				</td>
			</tr>
		</table>
	</form>
	
	<table border="1" width="90%">
		<tr>
			<th width="10%">글번호</th>
			<th width="*">제목</th>
			<th width="15%">작성자</th>
			<th width="10%">조회수</th>
			<th width="15%">작성일</th>
			<th width="10%">첨부파일</th>
		</tr>
		<c:choose>
			<c:when test="${empty boardList}">
				<tr>
					<td colspan="6" align="center">게시물이 없습니다.</td>
				</tr>
			</c:when>
			<c:otherwise>
				<c:forEach var="board" items="${boardList}" varStatus="loop">
					<tr>
						<td>${ board.idx }</td>
						<td><a href="./view.do?idx=${board.idx}">${ board.title }</a></td>
						<td>${ board.name }</td>
						<td>${ board.visitcount }</td>
						<td><fmt:formatDate value="${board.postdate}" pattern="yyyy-MM-dd hh:mm:ss"/></td>
						<td>
							<c:if test="${ not empty board.ofile }">
								<a href="./download.do?ofile=${ board.ofile }&sfile=${ board.sfile }&idx=${ board.idx}">[다운로드]</a>
							</c:if>
							<c:if test="${ empty board.ofile }">-</c:if>
						</td>
					</tr>
				</c:forEach>
			</c:otherwise>
		</c:choose>
	</table>
	<table border="1" width="90%">
		<tr align="center">
			<td></td>
			<td width="100%">
				<button type="button" onclick="location.href='./write.do'">글쓰기</button>
			</td>
		</tr>
	</table>
</body>
</html>
package dao;

import java.util.ArrayList;
import java.util.Map;

import dto.MVCBoardDTO;

public class MVCBoardDAO extends DBConnPool {
	public ArrayList<MVCBoardDTO> selectList(Map<String, Object> search) {
		ArrayList<MVCBoardDTO> boardList = new ArrayList<>();

		String sql = "select * from mvcboard ";
		if (search.get("searchWord") != null) {
			if (search.get("searchField").equals("all")) {
				sql += "where title like '%" + search.get("searchWord") + "%' " + "or content like '%"
						+ search.get("searchWord") + "%' ";
			} else {
				sql += "where " + search.get("searchField") + " like '%" + search.get("searchWord") + "%' ";
			}
		}
		sql += "order by idx desc";

		try {
			psmt = con.prepareStatement(sql);
			rs = psmt.executeQuery();
			while (rs.next()) {
				MVCBoardDTO b = new MVCBoardDTO();
				b.setIdx(rs.getInt("idx"));
				b.setName(rs.getString("name"));
				b.setTitle(rs.getString("title"));
				b.setContent(rs.getString("content"));
				b.setPostdate(rs.getDate("postdate"));
				b.setOfile(rs.getString("ofile"));
				b.setSfile(rs.getString("sfile"));
				b.setDowncount(rs.getInt("downcount"));
				b.setPass(rs.getString("pass"));
				b.setVisitcount(rs.getInt("visitcount"));
				boardList.add(b);
			}
			System.out.println("목록 가져오기 성공");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return boardList;
	}

	public int insertWrite(MVCBoardDTO b) {
		int result = 0;
		String sql = "insert into mvcboard(idx, name, title, content, pass, ofile, sfile) "
				+ "values(seq_board_num.nextval, ?, ?, ?, ?, ?, ?)";
		try {
			psmt = con.prepareStatement(sql);
			psmt.setString(1, b.getName());
			psmt.setString(2, b.getTitle());
			psmt.setString(3, b.getContent());
			psmt.setString(4, b.getPass());
			psmt.setString(5, b.getOfile());
			psmt.setString(6, b.getSfile());
			result = psmt.executeUpdate();
			System.out.println(result + "개 저장 완료");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return result;
	}

	public MVCBoardDTO getBoard(int idx) {
		MVCBoardDTO b = null;
		String sql = "select * from mvcboard where idx = ?";
		try {
			psmt = con.prepareStatement(sql);
			psmt.setInt(1, idx);
			rs = psmt.executeQuery();
			if (rs.next()) {
				b = new MVCBoardDTO();
				b.setIdx(rs.getInt("idx"));
				b.setName(rs.getString("name"));
				b.setTitle(rs.getString("title"));
				b.setContent(rs.getString("content"));
				b.setPostdate(rs.getDate("postdate"));
				b.setOfile(rs.getString("ofile"));
				b.setSfile(rs.getString("sfile"));
				b.setDowncount(rs.getInt("downcount"));
				b.setPass(rs.getString("pass"));
				b.setVisitcount(rs.getInt("visitcount"));
			}
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		return b;
	}

	public void updateVisitcount(int idx) {
		int result = 0;
		String sql = "update mvcboard set visitcount = visitcount + 1 where idx = ?";
		try {
			psmt = con.prepareStatement(sql);
			psmt.setInt(1, idx);
			result = psmt.executeUpdate();
			System.out.println(result + "개의 visitcount가 수정됨");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void downcountPlus(int idx) {
		int result = 0;
		String sql = "update mvcboard set downcount = downcount + 1 where idx = ?";
		try {
			psmt = con.prepareStatement(sql);
			psmt.setInt(1, idx);
			result = psmt.executeUpdate();
			System.out.println(result + "개의 downcount가 수정됨");
			
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
	}

	public boolean confirmedPassword(String pass, int idx) {
		boolean isCorr = true;
		String sql = "select count(*) from mvcboard where pass = ? and idx = ?";
		try {
			psmt = con.prepareStatement(sql);
			psmt.setString(1, pass);
			psmt.setInt(2, idx);
			rs = psmt.executeQuery();
			rs.next();			
			// 단일행으로 결과를 받기때문에 무조건 1개는 출력이 됨
			// count열이 0으로 나오면 false 반환하기 -> rs.getInt(1) == 0 
			if(rs.getInt(1) == 0) {
				isCorr = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isCorr;
	}

	public int deletePost(int idx) {
		int result = 0;
		String sql = "delete from mvcboard where idx = ?";
		try {
			psmt = con.prepareCall(sql);
			psmt.setInt(1, idx);
			result = psmt.executeUpdate();
			System.out.println(result + "개 삭제 완료");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	public int updatePost(MVCBoardDTO board) {
		int result = 0;
		String sql = "update mvcboard set title = ?, content = ?, ofile = ?, sfile = ? where idx = ? and pass = ?";
		try {
			psmt = con.prepareStatement(sql);
			psmt.setString(1, board.getTitle());
			psmt.setString(2, board.getContent());
			psmt.setString(3, board.getOfile());
			psmt.setString(4, board.getSfile());
			psmt.setInt(5, board.getIdx());
			psmt.setString(6, board.getPass());
			result = psmt.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
}

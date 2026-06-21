package epaw.lab4.repository;

import epaw.lab4.model.Comment;
import epaw.lab4.util.DBManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CommentRepository extends BaseRepository {

	private static CommentRepository instance;

	private CommentRepository() {
	}

	public static synchronized CommentRepository getInstance() {
		if (instance == null) {
			instance = new CommentRepository();
		}
		return instance;
	}

	public boolean addComment(Comment comment) {
		String sql = "INSERT INTO comments (tweetId, userId, content, timestamp) VALUES (?, ?, ?, ?)";
		try (PreparedStatement stmt = DBManager.getInstance().prepareStatement(sql)) {
			stmt.setInt(1, comment.getTweetId());
			stmt.setInt(2, comment.getUserId());
			stmt.setString(3, comment.getContent());
			stmt.setTimestamp(4, comment.getTimestamp());
			stmt.executeUpdate();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean removeComment(int commentId) {
		String sql = "DELETE FROM comments WHERE id = ?";
		try (PreparedStatement stmt = DBManager.getInstance().prepareStatement(sql)) {
			stmt.setInt(1, commentId);
			stmt.executeUpdate();
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	public List<Comment> getCommentsForTweet(int tweetId) {
		List<Comment> comments = new ArrayList<>();
		String sql = "SELECT c.id, c.tweetId, c.userId, c.content, c.timestamp, u.name, u.picture " +
				"FROM comments c " +
				"JOIN users u ON c.userId = u.id " +
				"WHERE c.tweetId = ? " +
				"ORDER BY c.timestamp ASC";
		try (PreparedStatement stmt = DBManager.getInstance().prepareStatement(sql)) {
			stmt.setInt(1, tweetId);
			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					Comment comment = new Comment();
					comment.setId(rs.getInt("id"));
					comment.setTweetId(rs.getInt("tweetId"));
					comment.setUserId(rs.getInt("userId"));
					comment.setUserName(rs.getString("name"));
					comment.setUserPicture(rs.getString("picture"));
					comment.setContent(rs.getString("content"));
					comment.setTimestamp(rs.getTimestamp("timestamp"));
					comments.add(comment);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return comments;
	}

	public int getCommentCount(int tweetId) {
		String sql = "SELECT COUNT(*) FROM comments WHERE tweetId = ?";
		try (PreparedStatement stmt = DBManager.getInstance().prepareStatement(sql)) {
			stmt.setInt(1, tweetId);
			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					return rs.getInt(1);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return 0;
	}
}

package epaw.lab4.service;

import epaw.lab4.model.Comment;
import epaw.lab4.repository.CommentRepository;
import java.sql.Timestamp;
import java.util.List;

public class CommentService {

	private static CommentService instance;
	private CommentRepository repository = CommentRepository.getInstance();

	private CommentService() {
	}

	public static synchronized CommentService getInstance() {
		if (instance == null) {
			instance = new CommentService();
		}
		return instance;
	}

	public boolean addComment(int tweetId, int userId, String userName, String content) {
		if (content == null || content.trim().isEmpty() || content.length() > 500) {
			return false;
		}
		Comment comment = new Comment(tweetId, userId, userName, content.trim());
		comment.setTimestamp(new Timestamp(System.currentTimeMillis()));
		return repository.addComment(comment);
	}

	public boolean removeComment(int commentId) {
		return repository.removeComment(commentId);
	}

	public List<Comment> getCommentsForTweet(int tweetId) {
		return repository.getCommentsForTweet(tweetId);
	}

	public int getCommentCount(int tweetId) {
		return repository.getCommentCount(tweetId);
	}
}

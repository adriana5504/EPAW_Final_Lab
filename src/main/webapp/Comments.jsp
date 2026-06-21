<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<c:choose>
  <c:when test="${empty comments}">
    <div class="w3-container w3-light-grey w3-padding-small">No comments yet.</div>
  </c:when>
  <c:otherwise>
    <div class="w3-container w3-small">
      <c:forEach var="cmt" items="${comments}">
        <div class="w3-row-padding w3-margin-bottom">
          <div class="w3-col s2">
            <img src="${cmt.userPicture}" alt="Avatar" class="w3-circle" style="width:36px">
          </div>
          <div class="w3-col s10">
            <strong>${cmt.userName}</strong> <span class="w3-opacity w3-small">${cmt.timestamp}</span>
            <div>${cmt.content}</div>
          </div>
        </div>
      </c:forEach>
    </div>
  </c:otherwise>
</c:choose>
<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags"%>

<style>
    /* 네비게이션 바 */
    .navbar {
        background: #3382f5;
        color: #fff;
        padding: 0;
        min-height: 48px;
        border-bottom: 1px solid #e5e7eb;
    }
    .navbar-top {
        display: flex;
        justify-content: flex-end;
        align-items: center;
        height: 28px;
        font-size: 14px;
        background: #2e7ad3;
        padding: 0 20px;
    }
    .navbar-logo {
        height: 54px;
        display: flex;
        align-items: center;
        gap: 14px;
    }
    .navbar-main {
        display: flex;
        align-items: center;
        justify-content: flex-start;
        padding: 0 40px;
        background: #fff;
        min-height: 70px;
        box-shadow: 0 2px 10px rgba(51, 130, 245, 0.04);
    }
    .navbar-logo img {
        height: 44px;
        margin-right: 8px;
    }
    .navbar-menu {
        display: flex;
        align-items: center;
        gap: 38px;
        margin-left: 50px;
    }
    .navbar-menu > li {
        list-style: none;
        position: relative;
    }
    .navbar-menu > li > a {
        font-weight: 600;
        color: #234087;
        padding: 16px 0 18px 0;
        display: block;
        text-decoration: none;
        font-size: 1.2rem;
        cursor: pointer;
        transition: color 0.2s;
    }
    .navbar-menu > li > a:hover {
        color: #3382f5;
    }
    /* 드롭다운 메뉴 */
    .dropdown-menu {
        display: none;
        position: absolute;
        left: 0;
        top: 100%;
        background: #fff;
        box-shadow: 0 4px 14px rgba(0,0,0,0.08);
        border-radius: 0 0 12px 12px;
        min-width: 180px;
        z-index: 999;
        padding: 16px 24px 20px 24px;
    }
    .dropdown-menu ul {
        padding: 0;
        margin: 0;
    }
    .dropdown-menu li {
        list-style: none;
        padding: 0;
        margin-bottom: 8px;
    }
    .dropdown-menu li:last-child {
        margin-bottom: 0;
    }
    .dropdown-menu a {
        color: #2e3a59;
        font-size: 1.05rem;
        text-decoration: none;
        transition: color 0.2s;
    }
    .dropdown-menu a:hover {
        color: #3382f5;
    }
    /* 마우스 오버 시 드롭다운 표시 */
    .navbar-menu > li:hover .dropdown-menu {
        display: block;
        animation: fadeInDown 0.23s;
    }
    @keyframes fadeInDown {
        0% { opacity: 0; transform: translateY(-10px);}
        100% { opacity: 1; transform: translateY(0);}
    }
    /* 프로필(오른쪽) */
    .navbar-profile {
        display: flex;
        align-items: center;
        margin-left: auto;
        gap: 14px;
        background: #eaf1fb;
        padding: 12px 18px 12px 16px;
        border-radius: 12px;
        box-shadow: 0 2px 8px rgba(51,130,245,0.07); /* 블루톤 그림자 */
    	border: 1.3px solid #b8d3fa; /* 연한 블루 테두리 */
    }
    .navbar-profile-img {
        width: 36px; height: 36px;
        background: #fff;
        border-radius: 50%;
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 2rem;
        color: #aaa;
        margin-right: 6px;
    }
    .navbar-profile-info {
        display: flex;
        flex-direction: column;
        gap: 1px;
    }
    .navbar-profile-id {
        color: #234087;
        font-size: 1.1rem;
        font-weight: 600;
        line-height: 1;
        letter-spacing: 1px;
    }
    .navbar-profile-role {
        color: #4c6187;
        font-size: 0.95rem;
        line-height: 1;
    }
    .navbar-profile-logout {
        margin-left: 12px;
        background: none;
        border: 1.5px solid #3382f5;
        color: #3382f5;
        border-radius: 6px;
        font-size: 1.07rem;
        padding: 4px 26px;
        cursor: pointer;
        font-weight: 500;
        transition: all 0.14s;
    }
    .navbar-profile-logout:hover {
        background: #3382f5;
        color: #fff;
    }
</style>
<sec:authorize access="isAuthenticated()">
  	<!-- 로그인 한 회원 정보를 principal 객체로부터 꺼내서 기본키인 email정보를 JSTL변수에 저장 -->
  	<sec:authentication property="principal.usersVo" var="usersVo" />	
  </sec:authorize>
<div class="navbar">
    <div class="navbar-main">
        <div class="navbar-logo">
		    <sec:authorize access="hasRole('ROLE_PROFESSOR')">
		        <a href="/professor/main">
		            <img src="/images/university.png" alt="대학교 로고" />
		        </a>
		    </sec:authorize>
		    <sec:authorize access="hasRole('ROLE_STUDENT')">
		        <a href="/student/main">
		            <img src="/images/university.png" alt="대학교 로고" />
		        </a>
		    </sec:authorize>
		    <sec:authorize access="hasRole('ROLE_SCHOOL')">
		        <a href="/school/main">
		            <img src="/images/university.png" alt="대학교 로고" />
		        </a>
		    </sec:authorize>
		</div>
        <ul class="navbar-menu">
            <li>
                <a href="/student/mypage">My Page</a>
                <div class="dropdown-menu">
                    <ul>
                        <li><a href="/student/volApplyList.do">나의 봉사신청 내역</a></li>
                    </ul>
                </div>
            </li>
            <li>
                <a href="/student/volList.do">봉사신청</a>
<!--                 <div class="dropdown-menu"> -->
<!--                     <ul> -->
<!--                         <li><a href="#">수강강좌</a></li> -->
<!--                         <li><a href="#">강의 게시판</a></li> -->
<!--                     </ul> -->
<!--                 </div> -->
            </li>
<!--             <li> -->
<!--                 <a>비교과 활동</a> -->
<!--                 <div class="dropdown-menu"> -->
<!--                     <ul> -->
<!--                         <li><a href="#">수강강좌</a></li> -->
<!--                         <li><a href="#">수강신청</a></li> -->
<!--                         <li><a href="#">이수확인</a></li> -->
<!--                     </ul> -->
<!--                 </div> -->
<!--             </li> -->
<!--             <li> -->
<!--                 <a>커뮤니티</a> -->
<!--                 <div class="dropdown-menu"> -->
<!--                     <ul> -->
<!--                         <li><a href="#">수강강좌</a></li> -->
<!--                         <li><a href="#">전체강좌</a></li> -->
<!--                         <li><a href="#">강좌개설</a></li> -->
<!--                     </ul> -->
<!--                 </div> -->
<!--             </li> -->
            <li>
                <a href="/student/chat/list">메시지</a>
            </li>
<!--             <li> -->
<!--                 <a>이용안내</a> -->
<!--                 <div class="dropdown-menu"> -->
<!--                     <ul> -->
<!--                         <li><a href="#">공지사항</a></li> -->
<!--                         <li><a href="#">Q&A</a></li> -->
<!--                         <li><a href="#">FAQ</a></li> -->
<!--                         <li><a href="#">자료실</a></li> -->
<!--                     </ul> -->
<!--                 </div> -->
<!--             </li> -->
            <li>
				<a href="/student/courseRegistrationList.do">수강신청</a>
            </li>
        </ul>
        
        <!-- 프로필/로그아웃 우측 배치 -->
        <sec:authorize access="isAuthenticated()">
        <div class="navbar-profile">
            <div class="navbar-profile-img">
            	<c:choose>
			        <c:when test="${not empty profileFile}">
			            <!-- DB에 프로필 이미지가 있으면 컨트롤러 호출 -->
			            <img src="${pageContext.request.contextPath}/student/profileImage?fileGroupNo=${profileFile.fileGroupNo}"
			                 alt="프로필" style="width:32px;height:32px;border-radius:50%;" />
			        </c:when>
			        <c:otherwise>
			            <!-- 없으면 기본 이미지 -->
			            <img src="${pageContext.request.contextPath}/images/default-profile.png" alt="프로필" style="width:32px;height:32px;border-radius:50%;" onerror="this.style.display='none'; this.parentNode.innerHTML='👤';" />
			        </c:otherwise>
			    </c:choose>
            </div>
            <div class="navbar-profile-info">
                <span class="navbar-profile-id">
                    ${usersVo.userName}
                    <c:if test="${not empty usersVo.userRole}">(${usersVo.userId})</c:if>
                </span>
            </div>
            <form action="${pageContext.request.contextPath}/logout" method="post" style="margin:0;">
                <button type="submit" class="navbar-profile-logout">로그아웃</button>
            </form>
        </div>
        </sec:authorize>
        
    </div>
</div>

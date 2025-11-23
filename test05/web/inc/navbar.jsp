<%@page import="model.Users"%>
<%@taglib uri = "http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page import="data.utils.API" %>

<nav class="navbar navbar-expand-lg bg-body-tertiary">
  <div class="container-fluid">
      <a class="navbar-brand" href="#">
          <img src="assets/icon/logo.png" width="50" height="40"/>
      </a>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarSupportedContent" aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
      <span class="navbar-toggler-icon"></span>
    </button>
    <div class="collapse navbar-collapse" id="navbarSupportedContent">
        <ul class="navbar-nav me-auto mb-2 mb-lg-0" style="margin: 0 auto">
        <li class="nav-item">
          <a class="nav-link active" aria-current="page" href="home">Home</a>
        </li>
      
        <li class="nav-item dropdown">
          <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown" aria-expanded="false">
            Category ${category.getName()}
          </a>
          <ul class="dropdown-menu">
              <c:forEach items="${listCategory}" var ="c">
            <li><a class="dropdown-item" href="./home?id_category=${c.id}">${c.getName()}</a></li>
            </c:forEach>
          </ul>
        </li>
        <c:if test="${user==null}">
          <li class="nav-item">
          <a class="nav-link" href="login">Login</a>
        </li>
        </c:if>
        <c:if test="${user!=null}">
                     <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown" aria-expanded="false">
                          Hi 
                          <%-- 
                          
                          --%>
                          <%
                              Users user = (Users)request.getSession().getAttribute("user");
                              String[] s=user.getName().split(" ");
                              out.print(s[s.length-1]);
                          %>
                        </a>
                        <ul class="dropdown-menu">
                              <li><a class="dropdown-item" href="#">
                                Profile
                              </a></li>
                              <li><a class="dropdown-item" href="logout">
                                Logout
                              </a></li>
                        </ul>
                      </li> 
                  </c:if>
          <li class="nav-item">
          <c:if test="${user == null}">
          <a class="nav-link" href="login">
              <img src="assets/icon/cart.png" width="30" height="30"/>
              <i>0</i>
          </a>
          </c:if>
              
          <c:if test="${user != null}">
          <a class="nav-link" href="cart">
              <img src="assets/icon/cart.png" width="30" height="30"/>
              <i>${cart.size()}</i>
          </a>
          </c:if>
      
        </li>
      </ul>
      <form class="d-flex" role="search">
        <input class="form-control me-2" type="search" placeholder="Search" aria-label="Search"/>
        <button class="btn btn-outline-success" type="submit">Search</button>
      </form>
    </div>
  </div>
</nav>
package in.Abhishek.servlet;

import in.Abhishek.model.User;
import in.Abhishek.service.UserService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

    private UserService userService =new UserService();
    @Override
    public  void  doPost(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException {
        Integer id =Integer.parseInt(httpServletRequest.getParameter("id"));
        String name= httpServletRequest.getParameter("name");
        String email =httpServletRequest.getParameter("email");
        String mobile=httpServletRequest.getParameter("mobile");

        if(id==null || email==null || name==null || mobile==null){
            httpServletResponse.setStatus(400);
            httpServletResponse.setContentType("application/json");
            httpServletResponse.getWriter().write(
                   "{\n" +
                          "  \"message\" : \"Some fields are missing\"\n" +
                   "}"
            );
        }
        User user=new User(id,name,email,mobile);
        User createdUser = userService.createUser(user);
        httpServletResponse.setContentType("application/json");
        httpServletResponse.setStatus(201);
        httpServletResponse.getWriter().write(
                "{\n" +
                        "  \"message\" : \"User added successfully\"\n" +
                        "}"
        );

    }
    @Override
    public void doGet(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException {
        String idParam =httpServletRequest.getParameter("id");
        if(idParam==null){
           List<User> users= userService.getAllUsers();
            httpServletResponse.setContentType("application/json");
            httpServletResponse.setStatus(200);
            httpServletResponse.getWriter().write(userToJson(users));

        }
        Integer id= Integer.parseInt(idParam);
        User userRes= userService.getUserById(id);

        if(userRes==null){
            httpServletResponse.setStatus(404);
            httpServletResponse.setContentType("application/json");

        }
        httpServletResponse.setContentType("application/json");
        httpServletResponse.setStatus(200);
        httpServletResponse.getWriter().write(userToJson(userRes));
    }
    @Override
    public  void doPut(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse){

    }
    @Override
    public  void  doDelete(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse){

    }
    private  String userToJson(User user){
        return  "{\n" +
                "    \"id\":" + user.getId() +",\n" +
                "    \"name\":" + user.getName() +",\n" +
                "    \"email\":" + user.getEmail() +",\n" +
                "    \"mobile\":" + user.getMobile() +"\n" +
                "}";
    }
    private  String  userToJson(List<User>users){
        StringBuilder stringBuilder=new StringBuilder();
        stringBuilder.append("[");

        for(int i=0;i<users.size();i++){
            stringBuilder.append(userToJson(users.get(i)));

            if(i<users.size()-1) {
                stringBuilder.append(",");
            }
        }

        stringBuilder.append("]");
        return  stringBuilder.toString();
    }

}

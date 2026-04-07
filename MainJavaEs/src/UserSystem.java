import java.util.ArrayList;


public class UserSystem {

    private final ArrayList<User> users;

    UserSystem(){
        this.users = new ArrayList<>();
    }

    public void registerUser(String userName, String password){
        boolean isExist = false;

        for (User u: users){
            if (u.getUserName().equals(userName)){
                System.out.println("User name already exists");
                isExist = true;
                break;
            }
        }
        if (!isExist){
            System.out.println("User name does not exist, you can add it");
            users.add(new User(userName,password));
        }
    }

    public void loginUser(String userName, String password){
        boolean exist = false;

        for (User u: users){
            if (u.getUserName().equals(userName)){
                if (u.getPassword().equals(password)){
                    System.out.println("User name and password are matched");
                    System.out.println("Login successful");
                    exist = true;
                    break;
                }else {
                    System.out.println("Wrong password");
                    return;
                }
            }
        }
        if (!exist){
            System.out.println("User do not exist");
        }
    }





}

package org.example.repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.entity.UserEntity;

import java.io.*;
import java.lang.reflect.Type;
import java.util.*;

public class UserRepository {
    private static UserRepository userRepository;

    private final static List<UserEntity> userArray = new ArrayList<>();


    private UserRepository(){}

    public static UserRepository getInstance(){
        if(userRepository==null){
            userRepository = new UserRepository();
        }
        return userRepository;
    }






    public void addUser(UserEntity entity) {
        List<UserEntity> list = getList();

        list.add(entity);
        saveList(list);

    }

    private void saveList(List<UserEntity> list) {

        try {
            FileOutputStream fileOutputStream = new FileOutputStream("users.txt");
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(list);
            objectOutputStream.close();
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }


    private List<UserEntity> getList() {
        try {
            FileInputStream fileInputStream = new FileInputStream("users.txt");
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            List<UserEntity> list = (List<UserEntity>) objectInputStream.readObject();
            objectInputStream.close();
            return list;
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return Collections.emptyList();
    }



  /*  private void saveToFile() {
       try(Writer writer = new FileWriter(FILE_NAME)){
           Gson gson = new GsonBuilder().setPrettyPrinting().create();
           gson.toJson(userArray,writer);
       }catch (IOException e){
           e.printStackTrace();
       }
    }
    private void loadFromFile(){
        File file = new File(FILE_NAME);
        if(!file.exists()) return;
        try(Reader reader = new FileReader(FILE_NAME)){
            Gson gson = new Gson();
            Type type = new TypeToken<ArrayList<UserEntity>>(){}.getType();
            List<UserEntity> list = gson.fromJson(reader,type);
            if(list!=null){
                userArray.addAll(list);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }*/

    public Optional<UserEntity> getPhoneNumberByNumber(String phoneNumber){
        if (userArray == null) return Optional.empty();

        return userArray.stream()
                .filter(u -> phoneNumber.equals(u.getPhoneNumber()))
                .findFirst();
    }

    public Optional<UserEntity> getUserByUserFullName(String fullName){
        return userArray.stream().filter(u-> u.getFullName().equals(fullName)).findFirst();
    }

    public Optional<UserEntity> getByEmail(String email){
        return userArray.stream().filter(u -> u.getEmail().equals(email)).findFirst();

    }

    public List<UserEntity> getAllUsers(){
        return userArray;
    }

   /* {
        List<UserEntity> list = getAllUsers();
        if(list.isEmpty()){
            UserEntity user = new UserEntity(UUID.randomUUID().toString(),"Alibek","99","aa","ali@fmail.com");
            addUser(user);
        }

    }*/
}

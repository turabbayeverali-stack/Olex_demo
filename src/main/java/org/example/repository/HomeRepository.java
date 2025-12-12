package org.example.repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import org.example.entity.Adres;
import org.example.entity.PostEntity;
import org.example.entity.UserEntity;
import org.example.enums.HomeType;
import org.example.enums.PostType;
import org.example.util.Util;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class HomeRepository {
    public static HomeRepository homeRepository;
    private HomeRepository(){loadFromFile();};

    public static HomeRepository getInstance(){
        if(homeRepository==null){
            homeRepository = new HomeRepository();
        }
        return homeRepository;
    }

    private final static List<PostEntity> postArray = new ArrayList<>();
    private final String FILE_NAME = "post.json";


    public void addPost(PostEntity postEntity){
        if(postEntity!=null){
            postArray.add(postEntity);
            saveToFile();
        }
    }

    private void saveToFile() {
        try(Writer writer = new FileWriter(FILE_NAME)){
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            gson.toJson(postArray,writer);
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
            List<PostEntity> list = gson.fromJson(reader,type);
            if(list!=null){
                postArray.addAll(list);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


  public List<PostEntity> getAllPost(){
        return postArray;
  }

    {
        List<PostEntity> list = getAllPost();
        if(list.isEmpty()){
            Adres adres = new Adres("Toshkent","Shayxontoxur ",28);
            PostEntity postEntity = new PostEntity(
                    UUID.randomUUID().toString(), HomeType.HOVLI,adres,320,4,
                    50000L, PostType.SOTISH,"AAARRRZZOONN", Util.currentUserid
            );
            addPost(postEntity);
        }
    }
}

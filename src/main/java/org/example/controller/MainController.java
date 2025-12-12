package org.example.controller;

import org.example.dto.AdresDto;
import org.example.dto.FilterDto;
import org.example.dto.PostDto;
import org.example.enums.HomeType;
import org.example.enums.PostType;
import org.example.repository.UserRepository;
import org.example.service.HomeService;
import org.example.util.Util;

import static org.example.util.Util.*;
public class MainController {
    public static MainController mainController;
    public  MainController(){};
    public static MainController getInstance(){
        if(mainController==null){
            mainController = new MainController();
        }
        return mainController;
    }
private final  static HomeService homeservice = HomeService.getInstance();
    private final static UserRepository userRepository = UserRepository.getInstance();
    public void menu(){
        while (true){
            System.out.println("""
                    1 E'lon joylash
                    2 O'zini elo'nlarini korish
                    3 E'lonlarni korish
                    4 Qdrish
                    0 Chqish""");
              switch (Util.getInt("Birini tanlen")){
                  case 1 ->  elon();
                  case 2-> meningelonlarim();
                  case 3 -> globalspost();
                  case 4 -> qdrish();
                  case 0 -> {
                      return ;
                  }
              }
        }
    }

    private void qdrish() {
        System.out.println("""
                Nima boyicha qidrmoqchisz?
                1 HomeType
                2 Manzil bo'yicha
                3 maydoni boyich
                4 Xonalar soni boyicha
                5 Price boyicha
                6 Post Type
                7 Hammasi boyicha
                0 Chqish
                """);
        switch (getInt("Birini tanlen")){
            case 1-> {
                String home  = getStr(("Kvartira , Hovli") + " Birini krting");
                HomeType homeType = HomeType.valueOf(home);
                FilterDto filterDto = new FilterDto(homeType,null,0,0,0,null);
                homeservice.filter(filterDto).forEach(System.out::println);
            }
            case 2-> {
                String adsress = getStr("Shaxara nomini krting");
                FilterDto filterDto = new FilterDto(null,adsress,0,0,0,null);
                homeservice.filter(filterDto).forEach(System.out::println);
            }
            case 3 -> {
                int maydon = getInt("Maydonini  krting");
                FilterDto filterDto = new FilterDto(null,null,0,maydon,0,null);
                homeservice.filter(filterDto).forEach(System.out::println);
            }
            case 4-> {
                int xaonaalrSoni = getInt("Xonalar sonini   krting");
                FilterDto filterDto = new FilterDto(null,null,xaonaalrSoni,0,0,null);
                homeservice.filter(filterDto).forEach(System.out::println);
            }

            case 5 -> {
                long price = getInt("Narxini  krting");
                FilterDto filterDto = new FilterDto(null,null,0,0,price,null);
                homeservice.filter(filterDto).forEach(System.out::println);
            }
            case 6-> {
                String type = getStr("(Xovli , Kvartira) birini krting");
                PostType postType = PostType.valueOf(type);
                FilterDto filterDto = new FilterDto(null,null,0,0,0,postType);
                homeservice.filter(filterDto).forEach(System.out::println);
            }
            case 7 -> {
                String city = getStr("Shaxarni krting");
                AdresDto adres = new AdresDto(city, null, 0);
                int field = getInt("Uy madonini krting");
                int romCount = getInt("Xonalar sonini krting");
                long price = getInt("Narxni krting");
                String postTpe = getStr("(Ijara , Sotish)" + "Birini krting");
                HomeType homeType = HomeType.valueOf(city);
                PostType postType = PostType.valueOf(postTpe);
                FilterDto filterDto = new FilterDto(homeType,adres.city(),romCount,field,price,postType);
                homeservice.filter1(filterDto).forEach(System.out::println);
            }
        }
    }




    private void globalspost() {
        homeservice.allpost().forEach(System.out::println);
    }

    private void  meningelonlarim() {
       homeservice.getMyPosts(currentUserid).forEach(System.out::println);
    }

    private void elon() {
            HomeType homeType;
            System.out.println("""
                    1 Kvartira
                    2 Hovli""");
            switch (getInt("Birini tanlen")) {
                case 1 -> homeType = HomeType.KAVARTIRA;
                case 2 -> homeType = HomeType.HOVLI;
                default -> {
                    System.out.println("Hato");
                    return;
                }
            }
            String city = getStr("Shaxarni krting");
            String street = getStr("Kocha nomini krting");
            int number = getInt("Uy raqamni krting");
            AdresDto adres = new AdresDto(city, street, number);
            int field = getInt("Uy madonini krting");
            int romCount = getInt("Xonalar sonini krting");
            long price = getInt("Narxni krting");
            System.out.println("""
                    1 Sotish
                    2 Ijara
                    """);
            PostType postType = null;
            int tanlash = getInt("Birini tanlen");
            if (tanlash == 1) {
                postType = PostType.SOTISH;
            } else if (tanlash == 2) {
                postType = PostType.IJARA;
            } else {
                System.out.println("Xatolik bor");
            }
            String description = getStr("Izoh yozing");
            PostDto postDto = new PostDto(homeType, adres, field, romCount, price, postType, description);
            homeservice.createPost(postDto);
            System.out.println("Post yaratildi");


    }

}

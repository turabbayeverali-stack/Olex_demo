package org.example.service;

import org.example.dto.AdresDto;
import org.example.dto.FilterDto;
import org.example.dto.PostDto;
import org.example.entity.Adres;
import org.example.entity.PostEntity;
import org.example.repository.HomeRepository;
import org.example.util.Util;

import java.util.List;
import java.util.UUID;

public class HomeService {
    private static HomeService homeService;

    private HomeService() {
    }


    public static HomeService getInstance() {
        if (homeService == null) {
            homeService = new HomeService();
        }
        return homeService;
    }

    private final static HomeRepository homerepository = HomeRepository.getInstance();


    public void createPost(PostDto postDto) {
        PostEntity postEntity = toEntity(postDto);
        homerepository.addPost(postEntity);

    }

    public PostEntity toEntity(PostDto postDto) {
        Adres adres = new Adres(postDto.adres().city(), postDto.adres().street(), postDto.adres().apartmentNumber());
        return new PostEntity(UUID.randomUUID().toString(), postDto.homeType(), adres, postDto.field(),
                postDto.roomCount(), postDto.price(), postDto.postType(), postDto.description(), Util.currentUserid);
    }

    public List<PostDto> getMyPosts(String userId){
        return homerepository.getAllPost().stream().filter((postEntity -> postEntity.getUserId().equals(userId))).map(this::postDto).toList();
    }

    public PostDto postDto( PostEntity postEntity){
        AdresDto adresDto = new AdresDto(postEntity.getAdres().getCity(),postEntity.getAdres().getStreet(),postEntity.getAdres().getApartmentNumber());
        return new PostDto(postEntity.getHomeType(),adresDto,postEntity.getField(),postEntity.getRoomCount(),postEntity.getPrice(),postEntity.getPostType(),postEntity.getDescription());

    }
public List<PostDto> filter (FilterDto filterDto){
        return allpost().stream().filter(dto ->
      (filterDto.homeType()!=null&&filterDto.homeType().equals(dto.homeType()))
      || (filterDto.addres()!=null&&filterDto.addres().equals(dto.adres().city()))
      || (filterDto.price()!=0&&filterDto.price()>= dto.price())
      ||(filterDto.romCount()!=0&&filterDto.romCount()>= dto.roomCount())
    ).toList();
}

public List<PostDto> filter1(FilterDto filterDto){
        return allpost().stream().filter(dto->
                        (filterDto.homeType()!=null&&filterDto.homeType().equals(dto.homeType()))
                && (filterDto.addres()!=null&&filterDto.addres().equals(dto.adres().city()))
                && (filterDto.price()!=0&& filterDto.price()>=dto.price())
                && (filterDto.romCount()!=0&&filterDto.romCount()>=dto.roomCount())
                ).toList();
}

    public List<PostDto> allpost() {
        return homerepository.getAllPost().stream().map(this::postDto).toList();
    }
}

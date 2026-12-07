package UserService.Spring.Boot.DTO;

public record EntityRes(Long id,String movie,
                        Integer rate,
                        float imdb,
                        String title,
                        Boolean complete){}


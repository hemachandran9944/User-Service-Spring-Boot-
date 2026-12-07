package UserService.Spring.Boot.Service;

import UserService.Spring.Boot.DTO.EntityRes;
import UserService.Spring.Boot.Modules.MovieEntity;
import UserService.Spring.Boot.Repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;



@Service

public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    public MovieEntity post(EntityRes res){

        MovieEntity movieEntity = MovieEntity.builder()
                .movie(res.movie())
                .rate(res.rate())
                .imdb(res.imdb())
                .title(res.title())
                .complete(res.complete() != null ? res.complete() : Boolean.FALSE)
                .build();
        return movieRepository.save(movieEntity);
    }



    @Transactional(readOnly = true)
    public EntityRes fetched(Long id){
        return toRespones(find(id));
    }



    @Transactional(readOnly = true)
    public List<EntityRes> fetchedAll(){
        return movieRepository.findAll().stream().map(this::toRespones).toList();
    }




    @Transactional
    public EntityRes put(EntityRes entityRes, Long id) {

        MovieEntity update = find(id);

        if (entityRes.movie() != null) {
            update.setMovie(entityRes.movie());
        }
        if (entityRes.rate() != null) {
            update.setRate(entityRes.rate());
        }
        if (entityRes.imdb() > 0f) {
            update.setImdb(entityRes.imdb());
        }
        if (entityRes.title() != null) {
            update.setTitle(entityRes.title());
        }
        if (entityRes.complete() != null) {
            update.setComplete(entityRes.complete());
        }

        MovieEntity saved = movieRepository.save(update);
        return toRespones(saved);
    }


    @Transactional
    public EntityRes patch (EntityRes entityRes, Long id){
        MovieEntity update = find(id);

        if (entityRes.movie() != null) {
            update.setMovie(entityRes.movie());
        }

        MovieEntity saved = movieRepository.save(update);
        return toRespones(saved);
    }


    @Transactional
    public void delete(Long id){
        movieRepository.delete(find(id));
    }


    @Transactional
    public long deleteAll(){
        long delete = movieRepository.count();
        movieRepository.deleteAll();
        return delete;
    }




    /* Entity Respones Helper*/

    EntityRes toRespones(MovieEntity res){
        return new EntityRes(
                res.getId(),
                res.getMovie(),
                res.getRate(),
                res.getImdb(),
                res.getTitle(),
                res.getComplete()
        );

    }



    /*Helper*/

    MovieEntity find(Long id){
        return movieRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Id is not found"));
    }



}

package UserService.Spring.Boot.Controller;

import UserService.Spring.Boot.DTO.ApiResponse;
import UserService.Spring.Boot.DTO.EntityRes;
import UserService.Spring.Boot.Modules.MovieEntity;
import UserService.Spring.Boot.Service.MovieService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/moive")
@RequiredArgsConstructor
public class MoiveController {

    @Autowired
    public MovieService movieService;


    @PostMapping
    public ResponseEntity<ApiResponse<MovieEntity>> post (@Valid @RequestBody EntityRes res){
        MovieEntity movieEntity = movieService.post(res);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("post creat successfully!", movieEntity));
    }




    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EntityRes>> fetch (@PathVariable Long id) throws Exception{
        EntityRes res = movieService.fetched(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("fetched sccessfullly", res));
    }



    @GetMapping
    public ResponseEntity<ApiResponse<List<EntityRes>>> fetchAll(){
        List <EntityRes> fetch = movieService.fetchedAll();
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("fetchedAll method creat successfulley!", fetch));
    }



    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EntityRes>> put (@RequestBody EntityRes entityRes, @PathVariable Long id){
        EntityRes update = movieService.put(entityRes, id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.success("put method creat successfulley!", update));
    }


    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<EntityRes>> patch (@RequestBody EntityRes entityRes, @PathVariable Long id){
        EntityRes patach = movieService.patch(entityRes, id);
        return ResponseEntity.status(HttpStatus.OK)
                    .body(ApiResponse.success("patch method creat successfully!", patach));
    }




    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        movieService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("deletedById successfully: " + id, null));
    }


    @DeleteMapping
    public ResponseEntity<ApiResponse<Long>> deleteAll() {
        long deletedCount = movieService.deleteAll();
        return ResponseEntity.ok(ApiResponse.success("All movies deleted successfully", deletedCount));
    }





}

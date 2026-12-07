package UserService.Spring.Boot.Modules;


import jakarta.persistence.*;
import lombok.*;

@jakarta.persistence.Entity
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "moive")
@Builder
public class MovieEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;


    @Column(nullable = false)
    private String movie;



    @Column(nullable = false)
    private Integer rate;


    @Column(nullable = false)
    private float imdb;

    @Column(nullable = false)
    private String title;


    @Column(nullable = false)
    private Boolean complete;



}

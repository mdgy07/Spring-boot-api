package sn.unchk.cours.Entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

//utilisation de l'annotation entity pour dire que notre class Client est à la fois une classe metier et en meme temp table dans notre base de donnee

@Entity
@NoArgsConstructor
@Getter
@Setter

public class Client {
    // faire l'annotation Id
    @Id
    // annotation @GeneratedVvalue en argument de type strategy avec comme valeur une
    // Generated de type identity pour dire que chaque valeur generer est unique et l'id est generé de facon auto incremente
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private  long id ;
    // pour dire que le nombre de caracteres max à renseigner est de 150 via l'annotation @Column
     @Column(length = 150)

     private String firstname;
     private  String lastname;
     @Column(unique = true,nullable = false)
     private   String email ;
      @OneToMany(mappedBy = "client")
      @JsonIgnore
     private List<Order> orders = new ArrayList<>();


}


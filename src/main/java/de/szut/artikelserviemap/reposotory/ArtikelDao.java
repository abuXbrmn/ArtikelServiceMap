package de.szut.artikelserviemap.reposotory;

import de.szut.artikelserviemap.model.Artikel;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
@Repository
public class ArtikelDao {
    Map<Long, Artikel> artikelListe;

    public ArtikelDao(){
    }
    public void initHashMap(){

    }
    public Artikel findByid(long id){
        return null;
    }
    List<Artikel>findAll(){
        return List.of();
    }
    public void  insert(Artikel artikel){
    }
    public void update (Artikel artikel){

    }
    public void delete  (long id ){
    }
}


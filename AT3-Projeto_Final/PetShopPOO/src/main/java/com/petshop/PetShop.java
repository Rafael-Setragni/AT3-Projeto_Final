package com.petshop;

import java.util.ArrayList;
import java.util.List;

public class PetShop {

    private List<Animal> animais = new ArrayList<>();
    private int proximoId = 1;

    public void cadastrarAnimal(Animal animal) {
        animais.add(animal);
    }

    public int gerarId() {
        return proximoId++;
    }

    public List<Animal> getAnimais() {
        return animais;
    }

    public Animal consultarPorId(int id) {
        for (Animal a : animais) {
            if (a.getId() == id) return a;
        }
        return null;
    }
}

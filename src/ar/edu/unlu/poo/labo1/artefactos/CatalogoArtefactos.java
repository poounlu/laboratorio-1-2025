package ar.edu.unlu.poo.labo1.artefactos;

import java.util.*;

public class CatalogoArtefactos {
  Set<Artefacto> conjuntoDeArtefactos = new HashSet<>();

  public void agregarArtefacto(Artefacto unArtefactoNuevo) {
    conjuntoDeArtefactos.add(unArtefactoNuevo);
  }

  public Set<Artefacto> obtenerArtefactosUnicos() {
    return conjuntoDeArtefactos;
  }

  public List<Artefacto> buscarArtefactosPorTipo(String amuleto) {
    return new ArrayList<>();
  }

  public Map<String, Integer> contarArtefactosPorTipo() {
    return new HashMap<>();
  }

  public Artefacto obtenerArtefactoMasPoderoso() {
    return null;
  }
}

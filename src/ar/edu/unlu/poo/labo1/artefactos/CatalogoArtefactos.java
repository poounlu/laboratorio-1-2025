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
    Map<String, Integer> cantidadArtefactosPorTipo = new HashMap<>();
    for (Artefacto artefacto : conjuntoDeArtefactos) {
      String tipo = artefacto.getTipo();
      int cantidad = cantidadArtefactosPorTipo.getOrDefault(tipo, 0);
      cantidadArtefactosPorTipo.put(tipo, cantidad+1);
    }
    return cantidadArtefactosPorTipo;
  }

  public Artefacto obtenerArtefactoMasPoderoso() {
    if (conjuntoDeArtefactos == null || conjuntoDeArtefactos.isEmpty()) {
      return null;
    }
    return Collections.max(conjuntoDeArtefactos, Comparator.comparing(Artefacto::getPoder));
  }
}

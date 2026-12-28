import java.util.Arrays;

public class QuickSortPivotes {
    private final ParticionadorLomuto particionador;

    public QuickSortPivotes(ParticionadorLomuto particionador) {
        this.particionador = particionador;
    }

    // TODO 2: Implementar QuickSort con pivote final y con pivote central.
    // - En ambos metodos: copiar el arreglo original, reiniciar el particionador,
    //   ordenar recursivamente usando particionador.particionar(copia, izq, der)
    //   y retornar new MetricasQuickSort(copia, comparaciones, intercambios).
    // - Para pivote central: antes de particionar, calcular medio = izq + (der - izq) / 2
    //   e intercambiar copia[medio] con copia[der].
    public MetricasQuickSort ordenarPivoteFinal(int[] original) {
        int[] copia = Arrays.copyOf(original, original.length);
        particionador.reiniciar();
        if (copia.length > 1) {
            quickSortFinal(copia, 0, copia.length - 1);
        }
        return new MetricasQuickSort(
                copia,
                particionador.getComparaciones(),
                particionador.getIntercambios()
        );
    }

    private void quickSortFinal(int[] arr, int izq, int der) {
        if (izq < der) {
            int p = particionador.particionar(arr, izq, der);
            quickSortFinal(arr, izq, p - 1);
            quickSortFinal(arr, p + 1, der);
        }
    }

    public MetricasQuickSort ordenarPivoteCentral(int[] original) {
        int[] copia = Arrays.copyOf(original, original.length);
        particionador.reiniciar();
        if (copia.length > 1) {
            quickSortCentral(copia, 0, copia.length - 1);
        }
        return new MetricasQuickSort(
                copia,
                particionador.getComparaciones(),
                particionador.getIntercambios()
        );
    }

    private void quickSortCentral(int[] arr, int izq, int der) {
        if (izq < der) {
            int medio = izq + (der - izq) / 2;
            particionador.intercambiar(arr, medio, der);
            int p = particionador.particionar(arr, izq, der);
            quickSortCentral(arr, izq, p - 1);
            quickSortCentral(arr, p + 1, der);
        }
    }
}


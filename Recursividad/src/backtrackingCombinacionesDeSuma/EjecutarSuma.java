package backtrackingCombinacionesDeSuma;

import java.util.ArrayList;

public class EjecutarSuma {

    public static void main(String[] args) {
        int n = 10;
        SumaBacktracking suma = new SumaBacktracking();
        ArrayList<Integer> numeros = new ArrayList<>();

        suma.combinacionesSuma(n, numeros, 0);

    }

}

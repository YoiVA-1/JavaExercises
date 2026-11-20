package Guia1;

import javax.swing.JOptionPane;

public class GuiaMain {

   public void Guia1() {
      int opcion = Integer.parseInt(JOptionPane.showInputDialog(null,
            "Bienvenido a lista de ejercicios Guia 1 \n" +
                  "1.Ejercicios Estructuras Condicionales\n" +
                  "2.Ejercicios practicos: ciclos for, while y arreglos.\n" +
                  "Ingrese una opcion de Ejercicio\n"));

      if (opcion == 1) {
         opcion = Integer.parseInt(
               JOptionPane.showInputDialog(null,
                     "1.ejercicio Estructuras Condicionales \n " +
                           "Lista de Ejercicios: \n" +
                           "1.Pida un numero entero al usuario e imprima si es Positivo, Negativo o Cero. Use if - else if - else.\n"
                           +
                           "2.Solicite un numero entero y determine si es Par o Impar. Use el operador modulo (%).\n" +
                           "3. Pida la edad del usuario. Si es >= 18 mostrar 'Puede ingresar', si es menor 'Acceso denegado', si es negativa 'Edad invalida'.\n"
                           +
                           "4. Solicite dos numeros y un operador (+, -, *, /). Realice la operacion con switch. Valide la division entre cero.\n"
                           +
                           "5.Pida un anio y determine si es bisiesto. Reglas: divisible entre 4, no entre 100, excepto si es divisible entre 400. \n" +
                           "6.Pida una nota entre 0 y 100 y clasifiquela: 90-100 Excelente, 80-89 Bueno, 70-79 Aceptable, 60-69 Insuficiente, <60 Reprobado. Valide el rango.\n" +
                           "7.Solicite tres numeros e imprima cual es el mayor. Extra: si hay empate entre dos o los tres, indicarlo.\n" +
                           "8.Solicite el valor de una compra y aplique descuento: >$500.000 = 20%, >$200.000 = 15%, >$100.000 = 10%. Mostrar valor original, descuento y total.\n"
                           +
                           "9Simule un login: usuario correcto 'admin', contrasena '1234'. Si coinciden mostrar 'Bienvenido', si no 'Credenciales incorrectas'. Use equals().\n" +
                           "10.Solicite peso (kg) y altura (m). Calcule IMC = peso / (altura * altura). Clasifique: <18.5 Bajo peso, 18.5-24.9 Normal, 25-29.9 Sobrepeso, >=30 Obesidad.\n"
                           +
                           "Ingrese una opcion\n" +
                           "\n" +
                           "\n" +
                           "\n" +
                           "\n" +
                           "\n" +
                           "\n")

         );

         if (opcion == 1) {
            Ejercicio1();
         }
         if (opcion == 2) {
            Ejercicio2();
         }
         if (opcion == 3) {
            Ejercicio3();
         }
         if (opcion == 4) {
            Ejercicio4();
         }
         if (opcion == 5) {
            Ejercicio5();
         }
         if (opcion == 6) {
            Ejercicio6();
         }
         if (opcion == 7) {
            Ejercicio7();
         }
         if (opcion == 8) {
            Ejercicio8();
         }
         if (opcion == 9) {
            Ejercicio9();
         }
         if (opcion == 10) {
            Ejercicio10();
         }

      } else if (opcion == 2) {

         System.out.println("Ingrese una opcion ");

         opcion = Integer.parseInt(
               JOptionPane.showInputDialog(null,
                     "2.Ejercicios practicos: ciclos for, while y arreglos. \n " +
                           "11.Imprimir los numeros del 1 al 50 usando un ciclo for.\n" +
                           "12.Mostrar los numeros del 50 al 1 usando un ciclo for.\n" +
                           "13.Imprimir todos los numeros pares del 1 al 100 usando un ciclo for.\n" +
                           "14.Imprimir todos los numeros impares del 1 al 100 usando un ciclo while.\n" +
                           "15.Calcular la suma de los numeros del 1 al 100 usando un ciclo for.\n" +
                           "16.Calcular la suma de los numeros impares del 1 al 50 usando un ciclo for.\n" +
                           "17.Mostrar la tabla de multiplicar del numero 7 usando un ciclo for.\n" +
                           "18.Mostrar las tablas de multiplicar del 1 al 10 usando ciclos for anidados.\n" +
                           "19.Contar cuantos numeros del 1 al 200 son multiples de 10 usando un ciclo for.\n" +
                           "20.Mostrar los numeros del 1 al 100 que sean divisibles entre 3 Y entre 5 simultaneamente..\n" +
                           "21.Calcular el factorial de un numero almacenado en una variable usando un ciclo for.\n" +
                           "22.Declarar un arreglo de 10 numeros e imprimir cada elemento usando un ciclo for.\n" +
                           "23.Calcular la suma de todos los elementos de un arreglo usando un ciclo for.\n" +
                           "24.Encontrar el numero mayor dentro de un arreglo usando un ciclo for.\n" +
                           "25.Encontrar el numero menor dentro de un arreglo usando un ciclo for.\n" +
                           "26.Contar cuantas veces aparece un numero especifico dentro de un arreglo.\n" +
                           "27.Imprimir un cuadrado de 6x6 asteriscos usando ciclos for anidados.\n" +
                           "28.Mostrar los primeros 20 numeros y su cubo (n^3) usando un ciclo for.\n" +
                           "29.Recorrer una cadena de texto e imprimir cada caracter en una linea usando un ciclo for.\n"
                           +
                           "Ingrese una opcion\n" +
                           "\n" +
                           "\n" +
                           "\n" +
                           "\n" +
                           "\n" +
                           "\n")

         );

         if (opcion == 11) {
            Ejercicio11();
         }

         if (opcion == 12) {
            Ejercicio12();
         }

         if (opcion == 13) {
            Ejercicio13();
         }

         if (opcion == 14) {
            Ejercicio14();
         }

         if (opcion == 15) {
            Ejercicio15();
         }

         if (opcion == 16) {
            Ejercicio16();
         }

         if (opcion == 17) {
            Ejercicio17();
         }

         if (opcion == 18) {
            Ejercicio18();
         }

         if (opcion == 19) {
            Ejercicio19();
         }

         if (opcion == 20) {
            Ejercicio20();
         }

         if (opcion == 21) {
            JOptionPane.showConfirmDialog(null, "Ingreso al Ejercicio 21");
            Ejercicio21();
         }

         if (opcion == 22) {
            Ejercicio22();
         }
         
         if (opcion == 23) {
            Ejercicio23();
         }

         if (opcion == 24) {
            Ejercicio24();
         }

         if (opcion == 25) {
            Ejercicio25();
         }

         if (opcion == 26) {
            Ejercicio26();
         }

         if (opcion == 27) {
            JOptionPane.showConfirmDialog(null, "Ingreso al Ejercicio 27");
            Ejercicio27();
         }

         if (opcion == 28) {
            Ejercicio28();
         }

         if (opcion == 29) {
            JOptionPane.showConfirmDialog(null, "Ingreso al Ejercicio 29");
            Ejercicio29();
         }

      } else {
         JOptionPane.showConfirmDialog(null, "Ingreso una opcion Invalidad");
      }

   }



      public void Ejercicio1() {
      Ejercicio1 Entero = new Ejercicio1();
      Entero.CalcularEntero();
   }

      public void Ejercicio2() {
      Ejercicio2 ParImpar = new Ejercicio2();
      ParImpar.CalcularParImpar();
   }

      public void Ejercicio3() {
      Ejercicio3 Edad = new Ejercicio3();
      Edad.verificarEdad();
   }

      public void Ejercicio4() {
      Ejercicio4 Operacion = new Ejercicio4();
      Operacion.Operaciones();
   }

      public void Ejercicio5() {
      Ejercicio5 Bisiesto = new Ejercicio5();
      Bisiesto.CalcularAnioBisiesto();
   }

   public void Ejercicio6() {
      Ejercicio6 ClasificarNota = new Ejercicio6();
      ClasificarNota.ClasificarNota();
   }

      public void Ejercicio7() {
      Ejercicio7 NumeroMayor = new Ejercicio7();
      NumeroMayor.NumeroMayor();
   }

      public void Ejercicio8() {
      Ejercicio8 Ventas = new Ejercicio8();
      Ventas.CalculoVentas();
   }

      public void Ejercicio9(){
      Ejercicio9 Login = new Ejercicio9();
      Login.Login();
   }

      public void Ejercicio10() {
      Ejercicio10 IMC = new Ejercicio10();
      IMC.CalcularIMC();
   }

   public void Ejercicio11() {
      Ejercicio11 Contador = new Ejercicio11();
      Contador.MostrarNumeros();
   }

      public void Ejercicio12() {
      Ejercicio12 ContadorReversa = new Ejercicio12();
      ContadorReversa.MostrarNumerosReversa();
   }

      public void Ejercicio13() {
      Ejercicio13 ContadorNumerosPar = new Ejercicio13();
      ContadorNumerosPar.NumerosParesContador();
   }

      public void Ejercicio14() {
      Ejercicio14 ContadorNumerosImpar = new Ejercicio14();
      ContadorNumerosImpar.NumerosImparesContador();
   }

      public void Ejercicio15() {
      Ejercicio15 SumaCien = new Ejercicio15();
      SumaCien.SumaCien();
   }

      public void Ejercicio16() {
      Ejercicio16 SumaImpares = new Ejercicio16();
      SumaImpares.SumaImpares();
   }

      public void Ejercicio17() {
      Ejercicio17 TablaDel7 = new Ejercicio17();
      TablaDel7.TablaMultiplicarDel7();
   }

      public void Ejercicio18() {
      Ejercicio18 MostrarTablas = new Ejercicio18();
      MostrarTablas.MostrarTablas();
   }

      public void Ejercicio19() {
      Ejercicio19 MultiplosDeCien = new Ejercicio19();
      MultiplosDeCien.NumerosMultiplosCien();
   }

      public void Ejercicio20() {
      Ejercicio20 MultiplosDeTresCinco = new Ejercicio20();
      MultiplosDeTresCinco.NumerosMultiplosTresCinco();
   }

   public void Ejercicio21() {
      Ejercicio21 FactorialDeUnNumero = new Ejercicio21();
      FactorialDeUnNumero.FactorialDeUnNumero();
   }

      public void Ejercicio22() {
      Ejercicio22 DiezNumeros = new Ejercicio22();
      DiezNumeros.DiezNumeros();
   }

      public void Ejercicio23() {
      Ejercicio23 SumaDiezNumeros = new Ejercicio23();
      SumaDiezNumeros.SumaDiezNumeros();
   }

      public void Ejercicio24() {
      Ejercicio24 NumeroMayor = new Ejercicio24();
      NumeroMayor.NumeroMayor();
   }

      public void Ejercicio25() {
      Ejercicio25 NumeroMenor = new Ejercicio25();
      NumeroMenor.NumeroMenor();
   }

      public void Ejercicio26() {
      Ejercicio26 BuscarNumero = new Ejercicio26();
      BuscarNumero.BuscarNumero();
   }

   public void Ejercicio27() {
      Ejercicio27 cuadrado = new Ejercicio27();
      cuadrado.MostraFiguraCuadrada();
   }

      public void Ejercicio28() {
      Ejercicio28 RaizCubica = new Ejercicio28();
      RaizCubica.MostrarRaizCubica();
   }

   public void Ejercicio29() {
      Ejercicio29 ImprimirLetra = new Ejercicio29();
      ImprimirLetra.ImprimirLetrasDeUnString();
   }

}

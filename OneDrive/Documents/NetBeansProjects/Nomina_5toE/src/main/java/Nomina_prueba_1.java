import java.util.Random;
import java.util.Scanner;
public class Nomina_prueba_1 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int continuar = 1;
            do {
            
       System.out.print("Cantidad de empleados: ");
        int n = sc.nextInt();
        
        sc.nextLine();

        String[] codigo = new String[n];
        String[] departamento = new String[n];
        String[] nombre = new String[n];
        String[] apellido = new String[n];
        double[] salarioNeto = new double[n];
        double[] descPrestamo = new double[n];

        double[] sfs = new double[n];
        double[] afp = new double[n];
        double[] isr = new double[n];
        double[] totalDesc = new double[n];
        double[] salarioTotal = new double[n];
        double[] salario_isr = new double[n];
        double[] salario_anual = new double[n];
        
        Random rand = new Random();
        
        for (int i = 0; i < n; i++) {

            codigo[i] = String.valueOf(i + 1);
            
            System.out.println("\nEmpleado #" + codigo[i]);

            System.out.print("Departamento: ");
            departamento[i] = sc.nextLine();

            System.out.print("Nombre: ");
            nombre[i] = sc.nextLine();

            System.out.print("Apellido: ");
            apellido[i] = sc.nextLine();

            System.out.print("Salario Neto: ");
            salarioNeto[i] = sc.nextDouble();
            sc.nextLine();

            System.out.print("Desc Prestamo (Enter = 0): ");
            String prestamoInput = sc.nextLine();
            
            int numeroRandom = rand.nextInt(9) + 1;

            char inicialNombre = nombre[i].toUpperCase().charAt(0);
            char inicialApellido = apellido[i].toUpperCase().charAt(0);

                codigo[i] = numeroRandom + "" + inicialNombre + inicialApellido + "2026";

            if (prestamoInput.isEmpty())
            {
                descPrestamo[i] = 0;
            }
            else {
                descPrestamo[i] = Double.parseDouble(prestamoInput);
            }

            

            sfs[i] = salarioNeto[i] * 0.0304;   
            afp[i] = salarioNeto[i] * 0.0287;
            salario_isr[i] = (salarioNeto[i] - sfs[i] - afp[i]);
            salario_anual[i] = salario_isr[i] * 12;
            
            if (salario_anual[i] <= 416220) {
    isr[i] = 0;
}
else if (salario_anual[i] <= 624329) {
    isr[i] = (salario_anual[i] - 416220) * 0.15;
}
else if (salario_anual[i] <= 867123) {
    isr[i] = (salario_anual[i] - 624329) * 0.20;
}
else {
    isr[i] = (salario_anual[i] - 867123) * 0.25;
}
            isr[i] = isr[i] / 12;

            totalDesc[i] = descPrestamo[i] + sfs[i] + afp[i]+ isr[i];
            salarioTotal[i] = salarioNeto[i] - totalDesc[i];
        }


System.out.println("\n======================================================================== *NOMINA* =========================================================================");

System.out.printf("%-10s | %-12s | %-10s | %-10s | %-14s | %-14s | %-10s | %-10s | %-10s | %-14s | %-14s\n",
        "Codigo", "Depto", "Nombre", "Apellido", "Salario",
        "Prestamo", "SFS", "AFP", "ISR", "Tot.Desc", "Sal.Final");

System.out.println("------------------------------------------------------"
        + "-------------------------''-------------------------------------------------------------------------");

for (int i = 0; i < n; i++) {

    System.out.printf("%-10s | %-12s | %-10s | %-10s | RD$%-11.2f | RD$%-11.2f | RD$%-7.2f | RD$%-7.2f | RD$%-7.2f | RD$%-11.2f | RD$%-11.2f\n",
            codigo[i], departamento[i], nombre[i], apellido[i],
            salarioNeto[i], descPrestamo[i],
            sfs[i], afp[i], isr[i],
            totalDesc[i], salarioTotal[i]);
}

        System.out.println("==============================================================================="
                + "============================================================================");
                
        do {
                System.out.println("=====================================");
                System.out.println("   1. modificar registros");
                System.out.println("   2. Salir");
                System.out.println("====================================");
                continuar = sc.nextInt();
                sc.nextLine();
                if (continuar==1) {
                    System.out.println("Ingresa el codigo del empleado que desea modificar");                                      String buscar = sc.nextLine();

boolean encontrado = false;

for (int i = 0; i < codigo.length; i++) {
    if (codigo[i].equalsIgnoreCase(buscar)) {

        System.out.println("Empleado encontrado:");
        System.out.println("Nombre: " + nombre[i] + " " + apellido[i]);
        System.out.println("Departamento: " + departamento[i]);
        System.out.println("Salario: " + salarioNeto[i] + "RD$");
                int j = 0;
        System.out.print("Departamento: ");
            departamento[j] = sc.nextLine();

            System.out.print("Nombre: ");
            nombre[j] = sc.nextLine();

            System.out.print("Apellido: ");
            apellido[j] = sc.nextLine();

            System.out.print("Salario Neto: ");
            salarioNeto[j] = sc.nextDouble();
            sc.nextLine();

            System.out.print("Desc Prestamo (Enter = 0): ");
             String prestamoInput = sc.nextLine();
             
             if (prestamoInput.isEmpty())
            {
                descPrestamo[i] = 0;
            }
            else {
                descPrestamo[i] = Double.parseDouble(prestamoInput);
            }
             
        System.out.println("====================================");
             
             System.out.println("Empleado modificado");
        System.out.println("Nombre: " + nombre[j] + " " + apellido[j]);
        System.out.println("Departamento: " + departamento[j]);
        System.out.println("Salario: " + salarioNeto[j] + "RD$");
        
        System.out.println("====================================");

        encontrado = true;
        
        break;
    }
}

if (!encontrado) {
    System.out.println("Código no existe.");
}
                } } while (continuar==1);
        } while (continuar==1);
    }
}
public class Main {

    interface PlanFinanciero {
        void ejecutarPlan();
    }

    interface PlanComunicacion {
        void comunicar();
    }



    static class AjusteInversiones implements PlanFinanciero {
        @Override
        public void ejecutarPlan() {
            System.out.println("Reestructurando portafolio y reduciendo exposición al riesgo.");
        }
    }

    static class ComunicadoPreventivo implements PlanComunicacion {
        @Override
        public void comunicar() {
            System.out.println("Enviando comunicado preventivo a inversionistas.");
        }
    }



    static class LiquidacionActivos implements PlanFinanciero {
        @Override
        public void ejecutarPlan() {
            System.out.println("Liquidando activos estratégicos para mantener liquidez inmediata.");
        }
    }

    static class RuedaPrensaUrgente implements PlanComunicacion {
        @Override
        public void comunicar() {
            System.out.println("Convocando rueda de prensa urgente para estabilizar el mercado.");
        }
    }

    interface CrisisBolsaFactory {
        PlanFinanciero crearPlanFinanciero();
        PlanComunicacion crearPlanComunicacion();
    }


    static class CaidaModeradaFactory implements CrisisBolsaFactory {

        @Override
        public PlanFinanciero crearPlanFinanciero() {
            return new AjusteInversiones();
        }

        @Override
        public PlanComunicacion crearPlanComunicacion() {
            return new ComunicadoPreventivo();
        }
    }

    static class CaidaCriticaFactory implements CrisisBolsaFactory {

        @Override
        public PlanFinanciero crearPlanFinanciero() {
            return new LiquidacionActivos();
        }

        @Override
        public PlanComunicacion crearPlanComunicacion() {
            return new RuedaPrensaUrgente();
        }
    }


    static class SimuladorBolsa {

        private PlanFinanciero planFinanciero;
        private PlanComunicacion planComunicacion;

        public SimuladorBolsa(CrisisBolsaFactory factory) {
            this.planFinanciero = factory.crearPlanFinanciero();
            this.planComunicacion = factory.crearPlanComunicacion();
        }

        public void ejecutarSimulacion() {
            System.out.println("=== INICIANDO SIMULACIÓN DE CRISIS BURSÁTIL ===");
            planFinanciero.ejecutarPlan();
            planComunicacion.comunicar();
            System.out.println("=== FIN DE SIMULACIÓN ===");
        }
    }

    public static void main(String[] args) {

        CrisisBolsaFactory factory;

        String tipoCrisis = "critica"; // Cambiar a "moderada" si se desea

        if (tipoCrisis.equalsIgnoreCase("moderada")) {
            factory = new CaidaModeradaFactory();
        } else {
            factory = new CaidaCriticaFactory();
        }

        SimuladorBolsa simulador = new SimuladorBolsa(factory);
        simulador.ejecutarSimulacion();
    }
}
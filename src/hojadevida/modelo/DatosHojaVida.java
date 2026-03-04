package hojadevida.modelo;

/**
 * Modelo de datos para la Hoja de Vida.
 */
public class DatosHojaVida {

    // ========== PERSONALIZA TUS DATOS AQUÍ ==========
    private String nombre = "WILSON ARLEY RUIZ RUIZ";
    private String titulo = "Estudiante de INGENIERIA INFORMATICA";
    private String ciudad = "POPAYÁN, COLOMBIA";
    private String telefono = "+57 313 454 2602";
    private String email = "w.ruiz@unimayor.edu.co";
    private String github = "github.com/tu-usuario";
    //-------------------------------------------------------
    private String[] habilidadesTecnicas = {"Java", "dominio de lenguaje de programacion", "Control de versiones", "estructura de datos"};
    private String[] habilidadesBlandas = {"Trabajo en equipo", "Comunicación", "Resolución de problemas", "autogestion", "curiosidad y aprendizaje continuo"};
    private String idiomas = "Español - Nativo\nEnglish - Básico (B2)";
    private String perfil = "Programador con sólida experiencia en desarrollo de aplicaciones utilizando lenguajes como Python, Java y JavaScript, enfocado en crear soluciones robustas y escalables. Comprometido con la calidad del código, el trabajo en equipo y la mejora continua mediante metodologías ágiles y aprendizaje constante. Apasionado por optimizar procesos tecnológicos, resolver problemas complejos y aportar valor a los proyectos en los que participa.";
    private String experiencia = "2024-2025\n[DESARROLLADOR DE FRONTEND] - [BANCOLOMBIA]\n[BOGOTÁ]";
    //---------------------------------------------------------------------
    private String educacion = "2024-2029\n[Ingenieria Informatica] - [Colegio Mayor del Cauca]\n[Popayán-Cauca]";
    private String[] areasInteres = {"Ciberseguridad", "Algoritmos", "Ingeniería de Software"};
    private String proyectos = "• [BREVE] - [Durante el desarrollo del proyecto, logré implementar una aplicación móvil que integró inteligencia artificial para ofrecer recomendaciones personalizadas de productos financieros, monitorización en tiempo real de transacciones y alertas de seguridad avanzadas. Todas las funcionalidades fueron desarrolladas siguiendo metodologías ágiles, asegurando entregas constantes y de alta calidad]";
    // =================================================

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getGithub() { return github; }
    public void setGithub(String github) { this.github = github; }
    public String[] getHabilidadesTecnicas() { return habilidadesTecnicas; }
    public void setHabilidadesTecnicas(String[] h) { this.habilidadesTecnicas = h; }
    public String[] getHabilidadesBlandas() { return habilidadesBlandas; }
    public void setHabilidadesBlandas(String[] h) { this.habilidadesBlandas = h; }
    public String getIdiomas() { return idiomas; }
    public void setIdiomas(String idiomas) { this.idiomas = idiomas; }
    public String getPerfil() { return perfil; }
    public void setPerfil(String perfil) { this.perfil = perfil; }
    public String getExperiencia() { return experiencia; }
    public void setExperiencia(String exp) { this.experiencia = exp; }
    public String getEducacion() { return educacion; }
    public void setEducacion(String ed) { this.educacion = ed; }
    public String[] getAreasInteres() { return areasInteres; }
    public void setAreasInteres(String[] a) { this.areasInteres = a; }
    public String getProyectos() { return proyectos; }
    public void setProyectos(String p) { this.proyectos = p; }

    public String getHabilidadesTecnicasFormateadas() {
        return "• " + String.join("\n• ", habilidadesTecnicas);
    }
    public String getHabilidadesBlandasFormateadas() {
        return "• " + String.join("\n• ", habilidadesBlandas);
    }
    public String getAreasInteresFormateadas() {
        return "• " + String.join("\n• ", areasInteres);
    }
}

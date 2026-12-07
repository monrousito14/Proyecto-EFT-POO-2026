    package com.monrousito14.luthierapp.model;

    public class Musico {

        private String rut;
        private String nombre;
        private String apellido;
        private int telefono;
        private String correo;

        public Musico(String rut, String nombre, String apellido, int telfono, String correo) {
            setRut(rut);
            setNombre(nombre);
            setApellido(apellido);
            setTelefono(telfono);
            setCorreo(correo);
        }

        public String getRut() {
            return this.rut;
        }

        public String getNombre() {
            return this.nombre;
        }

        public String getApellido() {
            return this.apellido;
        }

        public int getTelefono() {
            return this.telefono;
        }

        public String getCorreo() {
            return this.correo;
        }

        public void setRut(String rut) {
            if (rut == null || rut.trim().isEmpty()) {
                throw new IllegalArgumentException("El rut no puede estar vacio");
            }

            this.rut = rut;
        }

        public void setNombre(String nombre) {
            if (nombre == null || nombre.trim().isEmpty()) {
                throw new IllegalArgumentException("El nombre no puede estar vacio");
            }

            this.nombre = nombre;
        }

        public void setApellido(String apellido) {
            this.apellido = apellido;
        }

        public void setTelefono(int telefono) {
            if (String.valueOf(telefono).length() != 9) {
                throw new IllegalArgumentException("El telefono debe tener exactamente 9 digitos");
            }
            this.telefono = telefono;
        }

        public void setCorreo(String correo) {
            if (correo == null || correo.trim().isEmpty()) {
                throw new IllegalArgumentException("El correo no puede estar vacio");
            }

            if (correo.length() > 100) {
                throw new IllegalArgumentException("El correo no puede superar los 100 caracteres.");
            }

            this.correo = correo;

        }

    }

class VectorEspecial:
    def __init__(self, tam):
        
        self.vector = [0] * tam

       
        self.vector[0] = 8
        self.vector[1] = 5
        self.vector[2] = 9
        self.vector[3] = 1

    def obtener_inicial(self):
        return self.vector[0]

    def obtener_final(self):
        return self.vector[len(self.vector) - 1]

    def agregar_elemento_final(self, dato):
        nuevo_vector = [0] * (len(self.vector) + 1)
        for i in range(len(self.vector)):
            nuevo_vector[i] = self.vector[i]
        nuevo_vector[len(nuevo_vector) - 1] = dato
        self.vector = nuevo_vector

    def obtener_posicion_inicial(self):
        return 0

    def obtener_posicion_final(self):
        return len(self.vector) - 1

    def obtener_cantidad_elementos(self):
        return len(self.vector)

    def mostrar_todos_elementos(self):
        print("Elementos:", end=" ")
        for i in range(len(self.vector)):
            print(self.vector[i], end=" ")
        print()

    def insertar_en_posicion(self, pos, dato):
        if pos >= 0 and pos <= len(self.vector):
            nuevo_vector = [0] * (len(self.vector) + 1)
            for i in range(pos):
                nuevo_vector[i] = self.vector[i]
            nuevo_vector[pos] = dato
            for i in range(pos, len(self.vector)):
                nuevo_vector[i + 1] = self.vector[i]
            self.vector = nuevo_vector
        else:
            print("Posición inválida.")

    def insertar_al_inicio(self, dato):
        self.insertar_en_posicion(0, dato)

    def eliminar_en_posicion(self, pos):
        if pos >= 0 and pos < len(self.vector):
            nuevo_vector = [0] * (len(self.vector) - 1)
            for i in range(pos):
                nuevo_vector[i] = self.vector[i]
            for i in range(pos + 1, len(self.vector)):
                nuevo_vector[i - 1] = self.vector[i]
            self.vector = nuevo_vector
        else:
            print("Posición inválida.")

    def eliminar_inicio(self):
        self.eliminar_en_posicion(0)

    def eliminar_final(self):
        self.eliminar_en_posicion(len(self.vector) - 1)

    def invertir_arreglo(self):
        for i in range(len(self.vector) // 2):
            temp = self.vector[i]
            self.vector[i] = self.vector[len(self.vector) - 1 - i]
            self.vector[len(self.vector) - 1 - i] = temp

    def buscar_elemento(self, dato):
        for i in range(len(self.vector)):
            if self.vector[i] == dato:
                return i
        return -1



v1 = VectorEspecial(4)

continuar = True
while continuar:
    print("\n--- MENÚ ---")
    print("1. Mostrar todos los elementos")
    print("2. Obtener elemento inicial")
    print("3. Obtener elemento final")
    print("4. Insertar al final")
    print("5. Insertar al inicio")
    print("6. Insertar en posición específica")
    print("7. Eliminar inicio")
    print("8. Eliminar final")
    print("9. Eliminar en posición específica")
    print("10. Invertir vector")
    print("11. Buscar elemento")
    print("12. Salir")
    opcion = int(input("Selecciona una opción: "))

    if opcion == 1:
        v1.mostrar_todos_elementos()
    elif opcion == 2:
        print("Elemento inicial:", v1.obtener_inicial())
    elif opcion == 3:
        print("Elemento final:", v1.obtener_final())
    elif opcion == 4:
        dato_final = int(input("Dato a insertar al final: "))
        v1.agregar_elemento_final(dato_final)
    elif opcion == 5:
        dato_inicio = int(input("Dato a insertar al inicio: "))
        v1.insertar_al_inicio(dato_inicio)
    elif opcion == 6:
        pos = int(input("Posición donde insertar: "))
        dato_pos = int(input("Dato a insertar: "))
        v1.insertar_en_posicion(pos, dato_pos)
    elif opcion == 7:
        v1.eliminar_inicio()
    elif opcion == 8:
        v1.eliminar_final()
    elif opcion == 9:
        pos_eliminar = int(input("Posición a eliminar: "))
        v1.eliminar_en_posicion(pos_eliminar)
    elif opcion == 10:
        v1.invertir_arreglo()
        print("Vector invertido.")
    elif opcion == 11:
        buscar = int(input("Dato a buscar: "))
        encontrado = v1.buscar_elemento(buscar)
        if encontrado != -1:
            print("Elemento encontrado en posición:", encontrado)
        else:
            print("Elemento no encontrado.")
    elif opcion == 12:
        print("Saliendo...")
        continuar = False
    else:
        print("Opción inválida.")


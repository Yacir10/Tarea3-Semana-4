/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package ProductosServlet;

import Productos.com.Producto;
import ProductosDAO.ProductoDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 *
 * @author Usuario
 */
public class ProductoServlet extends HttpServlet {

    
     @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
       
        String nombre = request.getParameter("nombre");
        double precio = Double.parseDouble(
                request.getParameter("precio"));
        int stock = Integer.parseInt(
                request.getParameter("stock"));

        Producto producto =
                new Producto(nombre, precio, stock);

        ProductoDAO dao = new ProductoDAO();

        boolean resultado = dao.insertar(producto);

        request.setAttribute("resultado", resultado);

        request.getRequestDispatcher("mensaje.jsp")
                .forward(request, response);
    }
            
    }

    


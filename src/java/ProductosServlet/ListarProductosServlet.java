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
import java.util.List;

/**
 *
 * @author Usuario
 */
public class ListarProductosServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException {
    ProductoDAO dao = new ProductoDAO();

        List<Producto> lista = dao.listar();

        request.setAttribute("productos", lista);

        request.getRequestDispatcher("listarProductos.jsp")
               .forward(request, response);
    }

    
}    
        
            
    

    
    


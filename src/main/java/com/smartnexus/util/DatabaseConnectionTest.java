package com.smartnexus.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Test class to verify database connection and schema.
 */
public class DatabaseConnectionTest {
    
    private static final Logger logger = LoggerFactory.getLogger(DatabaseConnectionTest.class);
    
    public static void main(String[] args) {
        System.out.println("=== Test de connexion à la base de données SmartNexus ===\n");
        
        try {
            // Test de connexion
            DatabaseConnection dbConnection = DatabaseConnection.getInstance();
            
            System.out.println("1. Test de connexion à la base de données...");
            boolean isConnected = dbConnection.testConnection();
            
            if (isConnected) {
                System.out.println("   \u2705 Connexion réussie!");
                
                // Afficher les informations de la base de données
                try (Connection connection = dbConnection.getConnection()) {
                    DatabaseMetaData metaData = connection.getMetaData();
                    
                    System.out.println("\n2. Informations de la base de données:");
                    System.out.println("   - URL: " + metaData.getURL());
                    System.out.println("   - Produit: " + metaData.getDatabaseProductName());
                    System.out.println("   - Version: " + metaData.getDatabaseProductVersion());
                    System.out.println("   - Utilisateur: " + metaData.getUserName());
                    
                    // Vérifier si la base de données smartnexus existe
                    System.out.println("\n3. Vérification des tables dans la base de données:");
                    
                    ResultSet tables = metaData.getTables(null, null, "%", new String[]{"TABLE"});
                    int tableCount = 0;
                    
                    while (tables.next()) {
                        String tableName = tables.getString("TABLE_NAME");
                        System.out.println("   - " + tableName);
                        tableCount++;
                    }
                    
                    if (tableCount == 0) {
                        System.out.println("   \u26a0\ufe0f Aucune table trouvée. Vous devez importer le schéma de la base de données.");
                        System.out.println("   \ud83d\udccb Importez le fichier: smartnexus (1).sql");
                    } else {
                        System.out.println("   \u2705 " + tableCount + " table(s) trouvée(s)");
                        
                        // Vérifier les tables principales
                        System.out.println("\n4. Vérification des tables principales:");
                        checkTableExists(metaData, "meeting");
                        checkTableExists(metaData, "message");
                        checkTableExists(metaData, "channel");
                    }
                }
                
            } else {
                System.out.println("   \u274c Échec de connexion!");
                System.out.println("\n\u26a0\ufe0f Vérifiez:");
                System.out.println("   1. Que MySQL est en cours d'exécution sur localhost:3306");
                System.out.println("   2. Que la base de données 'smartnexus' existe");
                System.out.println("   3. Les identifiants dans database.properties");
                System.out.println("   4. Que phpMyAdmin est accessible sur http://localhost:8081");
            }
            
        } catch (Exception e) {
            System.err.println("Erreur lors du test: " + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("\n=== Fin du test ===");
    }
    
    private static void checkTableExists(DatabaseMetaData metaData, String tableName) {
        try {
            ResultSet table = metaData.getTables(null, null, tableName, new String[]{"TABLE"});
            if (table.next()) {
                System.out.println("   \u2705 Table '" + tableName + "' trouvée");
                
                // Compter les enregistrements
                try (Connection connection = DatabaseConnection.getInstance().getConnection();
                     java.sql.Statement stmt = connection.createStatement();
                     ResultSet rs = stmt.executeQuery("SELECT COUNT(*) as count FROM " + tableName)) {
                    
                    if (rs.next()) {
                        int count = rs.getInt("count");
                        System.out.println("      - " + count + " enregistrement(s)");
                    }
                }
            } else {
                System.out.println("   \u274c Table '" + tableName + "' non trouvée");
            }
        } catch (SQLException e) {
            System.out.println("   \u26a0\ufe0f Erreur en vérifiant la table '" + tableName + "': " + e.getMessage());
        }
    }
}

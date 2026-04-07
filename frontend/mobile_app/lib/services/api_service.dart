import 'dart:convert';
import 'package:http/http.dart' as http;
import '../models/etudiant.dart';

class ApiService {
  // Pour l'emulateur Android (10.0.2.2 = localhost)
  static const String baseUrl = 'http://10.0.2.2:8080/api/etudiants';
  
  // Pour un vrai appareil, utilisez l'IP de votre machine
  // static const String baseUrl = 'http://192.168.1.X:8080/api/etudiants';

  Future<List<Etudiant>> getEtudiants() async {
    try {
      final response = await http.get(Uri.parse(baseUrl));
      
      if (response.statusCode == 200) {
        List<dynamic> data = json.decode(response.body);
        return data.map((json) => Etudiant.fromJson(json)).toList();
      } else {
        throw Exception('Erreur: ${response.statusCode}');
      }
    } catch (e) {
      throw Exception('Erreur de connexion: $e');
    }
  }

  Future<Etudiant> addEtudiant(Etudiant etudiant) async {
    try {
      final response = await http.post(
        Uri.parse(baseUrl),
        headers: {'Content-Type': 'application/json'},
        body: json.encode(etudiant.toJson()),
      );
      
      if (response.statusCode == 201) {
        return Etudiant.fromJson(json.decode(response.body));
      } else {
        throw Exception('Erreur lors de l\'ajout');
      }
    } catch (e) {
      throw Exception('Erreur de connexion: $e');
    }
  }

  Future<void> deleteEtudiant(int id) async {
    try {
      final response = await http.delete(Uri.parse('$baseUrl/$id'));
      
      if (response.statusCode != 204) {
        throw Exception('Erreur lors de la suppression');
      }
    } catch (e) {
      throw Exception('Erreur de connexion: $e');
    }
  }
}

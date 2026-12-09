# MC – Practical 16

**Aim:** Flutter program to perform CRUD operations using SQLite.

## Step 1: Install the required packages

```bash
flutter pub add sqflite
flutter pub add path
```

## Step 2: Code

### `main.dart`

```dart
import 'package:flutter/material.dart';
import 'package:sqflite/sqflite.dart';
import 'package:path/path.dart' as p;

void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      title: 'SQLite CRUD',
      theme: ThemeData(colorSchemeSeed: Colors.blue, useMaterial3: true),
      home: const StudentPage(),
    );
  }
}

// Database operations
class DatabaseHelper {
  static Database? database;

  Future<Database> get db async {
    if (database != null) return database!;

    database = await openDatabase(
      p.join(await getDatabasesPath(), 'student.db'),
      version: 1,
      onCreate: (db, version) async {
        await db.execute(
          'CREATE TABLE students ('
          'id INTEGER PRIMARY KEY AUTOINCREMENT, '
          'name TEXT, course TEXT)',
        );
      },
    );

    return database!;
  }

  // CREATE
  Future<void> insertStudent(String name, String course) async {
    final d = await db;
    await d.insert('students', {'name': name, 'course': course});
  }

  // READ
  Future<List<Map<String, dynamic>>> getStudents() async {
    final d = await db;
    return d.query('students', orderBy: 'id DESC');
  }

  // UPDATE
  Future<void> updateStudent(int id, String name, String course) async {
    final d = await db;
    await d.update(
      'students',
      {'name': name, 'course': course},
      where: 'id = ?',
      whereArgs: [id],
    );
  }

  // DELETE
  Future<void> deleteStudent(int id) async {
    final d = await db;
    await d.delete('students', where: 'id = ?', whereArgs: [id]);
  }
}

class StudentPage extends StatefulWidget {
  const StudentPage({super.key});

  @override
  State<StudentPage> createState() => _StudentPageState();
}

class _StudentPageState extends State<StudentPage> {
  final DatabaseHelper helper = DatabaseHelper();

  List<Map<String, dynamic>> students = [];

  final nameController = TextEditingController();
  final courseController = TextEditingController();

  @override
  void initState() {
    super.initState();
    loadStudents();
  }

  // Display records
  Future<void> loadStudents() async {
    final data = await helper.getStudents();

    if (!mounted) return;

    setState(() {
      students = data;
    });
  }

  // Add or edit record
  void showForm({Map<String, dynamic>? student}) {
    final editing = student != null;

    nameController.text = editing ? student['name'] : '';
    courseController.text = editing ? student['course'] : '';

    showDialog(
      context: context,
      builder: (dialogContext) => AlertDialog(
        title: Text(editing ? 'Update Student' : 'Add Student'),
        content: Column(
          mainAxisSize: MainAxisSize.min,
          children: [
            TextField(
              controller: nameController,
              decoration: const InputDecoration(labelText: 'Student Name'),
            ),
            TextField(
              controller: courseController,
              decoration: const InputDecoration(labelText: 'Course'),
            ),
          ],
        ),
        actions: [
          TextButton(
            onPressed: () => Navigator.pop(dialogContext),
            child: const Text('Cancel'),
          ),
          ElevatedButton(
            onPressed: () async {
              final name = nameController.text.trim();
              final course = courseController.text.trim();

              if (name.isEmpty || course.isEmpty) {
                ScaffoldMessenger.of(context).showSnackBar(
                  const SnackBar(content: Text('Enter all details')),
                );
                return;
              }

              if (editing) {
                await helper.updateStudent(student['id'], name, course);
              } else {
                await helper.insertStudent(name, course);
              }

              if (!mounted) return;

              Navigator.pop(dialogContext);
              await loadStudents();
            },
            child: Text(editing ? 'Update' : 'Save'),
          ),
        ],
      ),
    );
  }

  @override
  void dispose() {
    nameController.dispose();
    courseController.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Student CRUD Using SQLite'),
        backgroundColor: Colors.blue,
        foregroundColor: Colors.white,
      ),
      body: students.isEmpty
          ? const Center(child: Text('No student records found'))
          : ListView.builder(
              itemCount: students.length,
              itemBuilder: (context, index) {
                final student = students[index];

                return Card(
                  margin: const EdgeInsets.all(8),
                  child: ListTile(
                    leading: CircleAvatar(child: Text('${student['id']}')),
                    title: Text(student['name']),
                    subtitle: Text(student['course']),
                    trailing: Wrap(
                      spacing: 0,
                      children: [
                        IconButton(
                          icon: const Icon(Icons.edit, color: Colors.blue),
                          onPressed: () => showForm(student: student),
                        ),
                        IconButton(
                          icon: const Icon(Icons.delete, color: Colors.red),
                          onPressed: () async {
                            await helper.deleteStudent(student['id']);
                            await loadStudents();
                          },
                        ),
                      ],
                    ),
                  ),
                );
              },
            ),
      floatingActionButton: FloatingActionButton(
        onPressed: () => showForm(),
        child: const Icon(Icons.add),
      ),
    );
  }
}
```

## Step 3: Run

```powershell
& "C:\Users\Admin\AppData\Local\Android\Sdk\platform-tools\adb.exe" connect 127.0.0.1:5555

flutter pub get

flutter run -d 127.0.0.1:5555
```

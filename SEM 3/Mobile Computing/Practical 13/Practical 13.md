# MC – Practical 13

**Aim:** Flutter program using a list.

## Step 1: Open DartPad

Open <https://dartpad.dev/> and write the code there.

## Step 2: Code

```dart
import 'package:flutter/material.dart';

void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});
  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      title: 'Student List',
      home: const StudentList(),
    );
  }
}

class StudentList extends StatelessWidget {
  const StudentList({super.key});
  @override
  Widget build(BuildContext context) {
    // Creating a List of students
    List<Map<String, dynamic>> students = [
      {'name': 'Rita', 'course': 'MCA', 'marks': 85},
      {'name': 'Mohit', 'course': 'MCA', 'marks': 78},
      {'name': 'Priya', 'course': 'BCA', 'marks': 92},
      {'name': 'Sneha', 'course': 'MCA', 'marks': 88},
      {'name': 'Rahul', 'course': 'BCA', 'marks': 75},
    ];

    return Scaffold(
      appBar: AppBar(title: const Text('Student List')),
      body: ListView.builder(
        itemCount: students.length,
        itemBuilder: (context, index) {
          return Card(
            margin: const EdgeInsets.all(8),
            child: ListTile(
              leading: CircleAvatar(child: Text('${index + 1}')),
              title: Text(
                students[index]['name'],
                style: const TextStyle(fontWeight: FontWeight.bold),
              ),
              subtitle: Text(
                'Course: ${students[index]['course']}\n'
                'Marks: ${students[index]['marks']}',
              ),
              trailing: const Icon(Icons.arrow_forward_ios),
            ),
          );
        },
      ),
    );
  }
}
```

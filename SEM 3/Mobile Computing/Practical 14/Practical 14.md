# MC – Practical 14

**Aim:** Flutter program using TextField, check box, buttons and drop-down.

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
      home: const InputDemo(),
    );
  }
}

class InputDemo extends StatefulWidget {
  const InputDemo({super.key});
  @override
  State<InputDemo> createState() => _InputDemoState();
}

class _InputDemoState extends State<InputDemo> {
  final TextEditingController nameController = TextEditingController();
  String course = 'MCA';
  String gender = 'Male';
  bool isChecked = false;
  bool isSwitched = false;
  double rating = 5;
  String message = '';
  @override
  void dispose() {
    nameController.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('Flutter Input Controls'),
        backgroundColor: Colors.blue,
        foregroundColor: Colors.white,
      ),
      body: SingleChildScrollView(
        padding: const EdgeInsets.all(16),
        child: Column(
          crossAxisAlignment: CrossAxisAlignment.start,
          children: [
            // TextField
            const Text('Enter Your Name', style: TextStyle(fontSize: 16)),
            TextField(
              controller: nameController,
              decoration: const InputDecoration(
                hintText: 'Enter name',
                border: OutlineInputBorder(),
                prefixIcon: Icon(Icons.person),
              ),
            ),
            const SizedBox(height: 15),
            // Dropdown
            const Text('Select Course'),
            DropdownButton<String>(
              value: course,
              isExpanded: true,
              items: ['MCA', 'BCA', 'BBA', 'MBA'].map((item) {
                return DropdownMenuItem(value: item, child: Text(item));
              }).toList(),
              onChanged: (value) {
                setState(() {
                  course = value!;
                });
              },
            ),
            const Divider(),
            // Radio Buttons
            const Text('Select Gender'),
            RadioGroup<String>(
              groupValue: gender,
              onChanged: (value) {
                setState(() {
                  gender = value!;
                });
              },
              child: const Column(
                children: [
                  RadioListTile<String>(title: Text('Male'), value: 'Male'),
                  RadioListTile<String>(title: Text('Female'), value: 'Female'),
                ],
              ),
            ),
            // Checkbox
            CheckboxListTile(
              title: const Text('I agree to the terms'),
              value: isChecked,
              onChanged: (value) {
                setState(() {
                  isChecked = value!;
                });
              },
            ),
            // Switch
            SwitchListTile(
              title: const Text('Enable Notifications'),
              value: isSwitched,
              onChanged: (value) {
                setState(() {
                  isSwitched = value;
                });
              },
            ),
            // Slider
            Text('Rating: ${rating.round()}'),
            Slider(
              value: rating,
              min: 1,
              max: 10,
              divisions: 9,
              label: rating.round().toString(),
              onChanged: (value) {
                setState(() {
                  rating = value;
                });
              },
            ),

            const SizedBox(height: 10),
            // Buttons
            Center(
              child: Wrap(
                spacing: 10,
                children: [
                  ElevatedButton(
                    onPressed: () {
                      setState(() {
                        message =
                            'Name: ${nameController.text}\n'
                            'Course: $course\n'
                            'Gender: $gender\n'
                            'Agreed: $isChecked\n'
                            'Notifications: $isSwitched\n'
                            'Rating: ${rating.round()}';
                      });
                    },
                    child: const Text('Submit'),
                  ),
                  OutlinedButton(
                    onPressed: () {
                      setState(() {
                        nameController.clear();
                        course = 'MCA';
                        gender = 'Male';
                        isChecked = false;
                        isSwitched = false;
                        rating = 5;
                        message = '';
                      });
                    },
                    child: const Text('Reset'),
                  ),
                ],
              ),
            ),
            const SizedBox(height: 15),
            Text(
              message,
              style: const TextStyle(fontSize: 16, color: Colors.blue),
            ),
          ],
        ),
      ),
    );
  }
}
```

package com.example.hello;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class EmployeeController {

    // ① DB操作の窓口（Repository）を用意する
    private final EmployeeRepository repository;

    // Spring Bootが自動的に窓口を準備して渡してくれます
    public EmployeeController(EmployeeRepository repository) {
        this.repository = repository;
    }

    // ② 全員のデータを取得するAPI (READ)
    @GetMapping("/employees")
    public List<Employee> getEmployees() {
        // 仮のリストではなく、DBから全件取得（SELECT *）！
        return repository.findAll();
    }

    // ③ 指定したIDの社員1人だけを取得するAPI (CHAIN / READ)
    @GetMapping("/employees/{id}")
    public Employee getEmployeeById(@PathVariable int id) {
        // DBからIDをキーにして検索し、見つからなければカラ(null)を返す
        return repository.findById(id).orElse(null);
    }

    // ④ 新しい社員データを登録するAPI (WRITE)
    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee newEmployee) {
        // DBにデータを保存（INSERT）！
        return repository.save(newEmployee);
    }

    // ⑤ 指定したIDの社員を削除するAPI (DELETE)
    @DeleteMapping("/employees/{id}")
    public void deleteEmployee(@PathVariable int id) {
        // DBから指定したIDのデータを削除！
        repository.deleteById(id);
    }
}
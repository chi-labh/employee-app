package com.example.hello;

import jakarta.persistence.*; // DBと紐づけるための魔法の部品をインポート

@Entity // 「このクラスはデータベースのテーブルと紐づきますよ」という宣言
@Table(name = "employees") // 「employees」という名前のテーブルを使う指定
public class Employee {

    @Id // これが主キー（RPGでいうK指定、プライマリーキー）の印
    @GeneratedValue(strategy = GenerationType.IDENTITY) // IDを自動で連番(SERIAL)にする設定
    private int id;

    private String name;
    private String department;

    // 空のコンストラクタ（データベースからデータを取り出す時に裏で自動的に使われます）
    public Employee() {
    }

    // 登録用のコンストラクタ（IDはDBが自動で振ってくれるので、名前と部署だけ受け取る用）
    public Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }

    // ID、名前、部署すべてを受け取るコンストラクタ
    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    // （以下、データを出し入れするためのGetterとSetterです。変更ありません）
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
}
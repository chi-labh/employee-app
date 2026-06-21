# 社員管理API (Employee Management API)

## 📖 概要
Spring BootとPostgreSQLを使用して構築した、社員情報を管理するためのREST APIです。
モダンなWeb開発の基礎を学ぶため、データの登録・取得・削除（CRUD処理）を実装し、データベースによるデータの永続化を行っています。

## 🛠 使用技術
- **言語**: Java 21
- **フレームワーク**: Spring Boot 3.x
- **データベース**: PostgreSQL 16
- **O/Rマッパー**: Spring Data JPA (Hibernate)
- **ビルドツール**: Gradle
- **開発環境**: IntelliJ IDEA Community Edition

## 🚀 API仕様（機能一覧）
- `GET /employees` : 全社員のリストを取得
- `GET /employees/{id}` : 指定したIDの社員情報を取得
- `POST /employees` : 新しい社員データを登録
- `DELETE /employees/{id}` : 指定したIDの社員データを削除

## ⚙️ 起動方法
1. PostgreSQLをインストール・起動します。
2. `application.properties` の設定を、ご自身のPostgreSQLのユーザー名・パスワードに合わせて変更します。
3. IntelliJ IDEA等でプロジェクトを開き、`HelloApplication.java` を実行してサーバーを立ち上げます。
4. `http://localhost:8080/employees` にアクセス、またはHTTPクライアント（test.http等）からリクエストを送信して動作を確認できます。

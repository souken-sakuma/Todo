C:\Users\user\git\Todoapplication\Todo



# ToDo アプリ（Task Management App）

Spring Boot × MySQL × Bootstrap を使用して作成した  
シンプルなタスク管理アプリです。

未経験者でも扱いやすい構成で、CRUD（作成・読み込み・更新・削除）を実装しています。

---

## 🚀 使用技術

### Backend
- Java 21
- Spring Boot 3.x
- Spring MVC
- Spring Data JPA
- Thymeleaf

### Frontend
- HTML / CSS
- Bootstrap 5

### Database
- MySQL 8.x

### Build Tool
- Gradle

---

## 🎯 アプリ概要

日々のタスクを管理するための Web アプリです。  
タスクの登録・一覧表示・編集・削除・完了チェックができます。

---

## ✨ 主な機能（CRUD）

### ✔ タスク一覧表示（Read）
- 登録されたタスクを一覧で表示
- 期限日が近い順に並べ替え
- 完了タスクはスタイル変更（取り消し線など）

### ✔ タスク登録（Create）
- タスク名、詳細、期限日を入力して登録
- バリデーションあり（タスク名必須）

### ✔ タスク編集（Update）
- 既存タスクの内容を編集
- ステータス（未完了 / 完了）を変更可能

### ✔ タスク削除（Delete）
- タスクを削除
- 削除前に確認ダイアログを表示

---

## 🗂 画面一覧

- `/tasks` … タスク一覧画面  
- `/tasks/new` … 新規作成画面  
- `/tasks/{id}/edit` … 編集画面  

---

## 🛢 データベース構成（MySQL）

### テーブル：`tasks`

| カラム名     | 型            | 説明 |
|--------------|---------------|------|
| id           | BIGINT        | 主キー |
| title        | VARCHAR(100)  | タスク名 |
| description  | TEXT          | 詳細 |
| due_date     | DATE          | 期限日 |
| status       | TINYINT       | 0=未完了 / 1=完了 |
| created_at   | DATETIME      | 作成日時 |
| updated_at   | DATETIME      | 更新日時 |

---

## ⚙️ セットアップ方法

### 1. リポジトリをクローン

```bash
git clone https://github.com/souken-sakuma/Todo.git
cd Todo




CREATE DATABASE todo_app;


spring.datasource.url=jdbc:mysql://localhost:3306/todo_app?serverTimezone=Asia/Tokyo
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true


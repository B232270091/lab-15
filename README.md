# Лаборатори 15 — Git workflow, PR review ба CI

- **Нэр** Н.Ган-Оргил
- **Оюутны код** B232270091
- **Хичээл** F.CSA313 — Программ хангамжийн чанарын баталгаа ба тест

Локал ажиллуулалт Windows 11 дээр, GitHub Actions дахь ажиллуулалт Ubuntu ба Temurin 17 дээр хийгдсэн. Доорх нь `java -version`, `mvn -version` командын гаралт. [Хувилбарын бүтэн гаралт](results/versions.txt)

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2 (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM Temurin-17.0.21.1+2 (build 17.0.21.1+2, mixed mode, sharing)
Apache Maven 3.9.9 (8e8579a9e76f7d015ee5ec7bfcdc97d260186937)
Maven home: %USERPROFILE%\Desktop\lab2\.tools\apache-maven-3.9.9
Java version: 17.0.21.1, vendor: Eclipse Adoptium, runtime: %USERPROFILE%\Desktop\lab2\.tools\lab15-work\jdk\jdk-17.0.21.1+2
Default locale: en_US, platform encoding: Cp1252
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

## 1. Starter ба хамгаалагдсан main

Starter дээр 4 тест давж, Checkstyle 0 зөрчилтэй, JaCoCo-ийн шалгалт ногоон гарсан. [Локал гаралт](results/mvn-verify-start.txt) · [Анхны GitHub Actions build](https://github.com/B232270091/lab-15/actions/runs/49854584374)

`main`-д дараах дүрмүүд идэвхтэй.

- Өөрчлөлт PR-аар орно. Ганцаарчилсан горимын required approvals нь **0**.
- GitHub Actions-ийн `build` check амжилттай байх, PR-ийн салаа `main`-ийн сүүлийн хувилбартай нийцсэн байх шаардлагатай.
- Force push хоригтой. Дүрмийг тойрч гарах эрхтэй хэрэглэгчийн жагсаалт хоосон.
- Merge хийх арга нь squash.

Тусгаарласан checkout-оос шууд push туршихад GitHub доорх мессежээр татгалзсан. [Татгалзсан бүтэн гаралт](results/direct-push-rejected.txt) · [Идэвхтэй ruleset](https://github.com/B232270091/lab-15/rules/29718445)

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
```

## 2–3. PR #1 ба мөрийн review

`multiply`, `divide` үйлдлийг зургаан шинэ тесттэй нэмэхэд нийт 10 тест давсан. Үржүүлэхэд эерэг, сөрөг, тэг утгыг шалгасан. Хуваахад энгийн хуваалт, `divide(-7, 2) == -3`, тэг хуваарийн `assertThrows` орсон. [PR #1](https://github.com/B232270091/lab-15/pull/1) · [Эхний локал хэмжилт](results/mvn-verify-pr1.txt)

Нэг цагийн завсрын дараа гурван санал мөрийн хэлэлцүүлэгт орж, хариу бүрийг засвартай нь холбоод үлдээсэн.

| Олдвор | Checklist-ийн чиглэл | Хариу ба засвар |
|---|---|---|
| Сөрөг хуваагчийн жишээ дутуу. | Тестүүд | `divide(7, -2) == -3` гэсэн тусдаа кейс нэмсэн. [Хэлэлцүүлэг](https://github.com/B232270091/lab-15/pull/1#discussion_r4951271538) |
| Нийтийн `divide` аргын тайлбар таслах дүрэм, exception-ийг дурдаагүй. | Уншигдах байдал | Тэг рүү таслах болон тэг хуваарийн `IllegalArgumentException`-ийг Javadoc-д бичсэн. [Хэлэлцүүлэг](https://github.com/B232270091/lab-15/pull/1#discussion_r4951271551) |
| Үржүүлэх тестэд `int`-ийн хоёр хязгаар хамрагдаагүй. | Зөв байдал ба тестүүд | `Integer.MIN_VALUE`, `Integer.MAX_VALUE`-г 1-ээр үржүүлэхэд утга хэвээр болохыг шалгасан. [Хэлэлцүүлэг](https://github.com/B232270091/lab-15/pull/1#discussion_r4951271562) |

Дараагийн commit-д 12 тест давж, ногоон build-ийн дараа PR #1 squash merge болсон. [Засварын локал гаралт](results/mvn-verify-pr1-reviewed.txt) · [GitHub Actions](https://github.com/B232270091/lab-15/actions/runs/49875448332)

## 4. PR #2-ийн улаан ба ногоон төлөв

| Commit | GitHub build | Үр дүн | Локал гаралт |
|---|---|---|---|
| `2245554` | Улаан | Checkstyle 6 зөрчилтэй. Merge түгжигдсэн. | [Checkstyle](results/pr2-1-checkstyle.txt) |
| `764c1a3` | Улаан | Checkstyle 0 зөрчил, 12 тест ногоон. Хамралт 70%, доод босго 80%. Merge түгжигдсэн хэвээр. | [JaCoCo](results/pr2-2-coverage.txt) |
| `9d036a9` | Ногоон | Бутархай хувь, тэг хуваарийн 2 тест нэмэгдэж нийт 14 тест давсан. | [Ногоон гаралт](results/pr2-3-green.txt) |

Checkstyle-д нэршлийн 1, `if` блокийн хаалтын 1, операторын хоёр талын зайн 4 зөрчил гарсан.

```text
You have 6 Checkstyle violations.
```

Checkstyle `validate` шатанд эхэлж унасан тул Maven `test` болон `verify` шатанд хүрээгүй. Иймээс эхний логт Surefire, JaCoCo-ийн хэмжилт гараагүй. Хэв маягийг засахад Surefire-ийн 12 тест бүгд давсан ч шинэ методыг огт дуудаагүй тул JaCoCo `verify` шатанд дараах мөрийг гаргасан.

```text
lines covered ratio is 0.70, but expected minimum is 0.80
```

`percentOf(1, 8)`-ийн 12.5 хариу, `percentOf(7, 0)`-ийн 0.0 хариуг тестэлсний дараа CI ногоон болж PR #2 squash merge болсон. Эцсийн JaCoCo тайланд шугамын **10/10**, салааны **4/4** хамралт бүртгэгдсэн. [PR #2-ын commit түүх](https://github.com/B232270091/lab-15/pull/2/commits) · [GitHub build-ийн нотолгоо](results/github-checks.txt) · [Хамралтын CSV](results/jacoco-final.csv)

## Дүгнэлт

Review дээр ногоон build-тэй байсан кодын аргын гэрээг тодруулах хэрэгтэйг олсон. Сөрөг хуваагч болон `int`-ийн хязгаарын жишээг нэмснээр тестийн шалгаж буй зан төлөв тодорхой болсон. Checkstyle нэршил, хаалт, зайн зөрчлийг нэгэн адил дүрмээр шууд барьсан. JaCoCo өмнөх 12 тест давсан үед ч шинэ үйлдлийг огт ажиллуулаагүйг илрүүлсэн. Улаан үр дүн бүрийн дараа нэг төрлийн өөрчлөлт хийснээр аль хаалга, аль шалтгаанаар унасныг тусгаарлаж чадсан. Жижиг кодын өөрчлөлттэй PR-аар явахад review-ийн хариуг тодорхой тест эсвэл мөртэй холбоход амар байсан. Курсын төсөлдөө feature салаа, мөрийн review, ногоон CI гэсэн дарааллыг ашиглана.

## Дахин ажиллуулах

```bash
mvn -B verify
```

Тестүүд Java 17-д ажиллана. [Review checklist](review-checklist.md) · [Хэмжилтийн хавтас](results/)

# Лаб 15 — Git workflow, PR review, CI

**Оюутан:** Я. Төгөлдөр  
**Оюутны код:** B242270806  
**GitHub:** [tuguldury4-sudo/lab15-sqat](https://github.com/tuguldury4-sudo/lab15-sqat)  
**Гүйцэтгэсэн хэлбэр:** ганцаарчилсан self-review

## Орчны хувилбар

`results/versions.txt`-ийн бодит гаралт:

```text
openjdk version "21.0.13.1" 2026-11-17 LTS
OpenJDK Runtime Environment Microsoft-16059585 (build 21.0.13.1+2-LTS)
OpenJDK 64-Bit Server VM Microsoft-16059585 (build 21.0.13.1+2-LTS, mixed mode, sharing)
Apache Maven 3.10.3 (4234abdc589185140e07bdddc1df8641e20288df)
Maven home: D:\turshilt\.tools\apache-maven-3.10.3
Java version: 21.0.13.1, vendor: Microsoft
Default locale: en_US, platform encoding: UTF-8, time zone: Asia/Ulaanbaatar
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

Төсөл Java 17 bytecode үүсгэхээр `maven.compiler.release=17` тохируулгатай бөгөөд GitHub Actions
Temurin 17 дээр ажилладаг. Локал нотолгоонд тухайн машины Java 21 орчныг өөрчлөлгүй бүртгэв.

## Branch protection

`main` салбарт `protect-main` ruleset идэвхтэй:

- өөрчлөлт зөвхөн Pull Request-ээр орно;
- `build` status check амжилттай байх ёстой;
- салбар merge хийхийн өмнө шинэчлэгдсэн байх ёстой;
- force push болон branch устгал хоригтой;
- bypass жагсаалт хоосон, ганцаарчилсан хувилбар тул required approvals нь 0.

Шууд push хийх туршилтыг GitHub татгалзсан. Бүрэн гаралт
[`results/direct-push-rejected.txt`](results/direct-push-rejected.txt)-д байгаа бөгөөд гол мөрүүд нь:

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
```

## PR #1 — multiply ба divide

[PR #1: feat: multiply and divide with tests](https://github.com/tuguldury4-sudo/lab15-sqat/pull/1)
нь `multiply`, `divide` болон зургаан үндсэн тестээр эхэлсэн. Review-ийн засварын дараа эерэг
үлдэгдэлтэй хуваалтын тест нэмэгдэж, нийт 11 тесттэй ногоон CI-ээр merge хийгдсэн.
`divide(10, 0)` нь `assertThrows`-оор шалгагдана.

| Олдвор | Checklist-ийн чиглэл | Авторын хариу |
|---|---|---|
| `multiply`-ийн `int` overflow гэрээ тодорхойгүй | Correctness, edge case, documentation | Зөвшөөрсөн; Java-гийн `int` overflow дүрэм үйлчлэхийг Javadoc-д `7ccf02b` commit-оор нэмсэн. |
| Зөвхөн сөрөг үлдэгдэлтэй `-7 / 2`-ыг шалгасан | Test quality, boundary/edge case | Зөвшөөрсөн; `dividePositiveTruncatesTowardZero` тестийг `7ccf02b` commit-оор нэмсэн. |

Хоёр inline сэтгэгдэлд PR дээр хариулж, засварын commit-ийг push хийсний дараа thread-үүдийг
resolve хийсэн. Локал гурван хаалганы ногоон үр дүн
[`results/mvn-verify-pr1.txt`](results/mvn-verify-pr1.txt)-д хадгалагдсан.
AI-аар хийсэн review-ийн нэр, prompt, гаралт болон олдвор бүрийн шийдвэрийг
[`review-ai.md`](review-ai.md)-д бүртгэсэн.

## PR #2 — Checkstyle улаан → JaCoCo улаан → ногоон

[PR #2: feat: percent with staged CI failures](https://github.com/tuguldury4-sudo/lab15-sqat/pull/2)
нь дараах гурван commit болон GitHub Checks түүхтэй:

1. `0b635f5` — зориудын муу `Percent_Of` код: Checkstyle зургаан зөрчил илрүүлж build унасан.
2. `da956d1` — зөвхөн нэр, хаалт, зайг зассан: Checkstyle ба 11 тест ногоон болсон ч JaCoCo унасан.
3. `55b0541` — `percentOf`-ийн ердийн ба `b == 0` тест нэмсэн: 13 тест болон бүх хаалга ногоон болсон.

Логийн гол мөрүүд:

```text
[INFO] There are 6 errors reported by Checkstyle 9.3 with checkstyle.xml ruleset.
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.70, but expected minimum is 0.80
[INFO] Tests run: 13, Failures: 0, Errors: 0, Skipped: 0
[INFO] All coverage checks have been met.
[INFO] BUILD SUCCESS
```

Нотолгоо нь [`results/pr2-1-checkstyle.txt`](results/pr2-1-checkstyle.txt),
[`results/pr2-2-coverage.txt`](results/pr2-2-coverage.txt),
[`results/pr2-3-green.txt`](results/pr2-3-green.txt)-д бий. Эхний логт JaCoCo-ийн мөр байхгүй нь
Maven `validate` үеийн Checkstyle унаснаар lifecycle `test`, `verify` үе рүү үргэлжлээгүйтэй холбоотой.

## Дүгнэлт

Self-review нь CI хэмжиж чадахгүй API-ийн overflow гэрээ тодорхойгүй байсныг олсон. Мөн review
нь сөрөг хуваалтын тесттэй мөртлөө эерэг үлдэгдэлтэй хуваалтын жишээ дутууг илрүүлсэн. Харин
Checkstyle хүн алдаж болох нэршил, хаалт, операторын зургаан хэв маягийн зөрчлийг тогтмол дүрмээр
шууд барив. JaCoCo тестгүй шинэ салаануудын улмаас мөрийн хамралт 0.70 болсныг хүний таамгаас
үл хамааран merge-ийг хориглов. Жижиг PR болон богино commit бүрийн дараах Checks нь аль өөрчлөлт
ямар хаалгыг унагасныг хурдан тогтооход тусалсан. Улаан ба ногоон төлөвийг тусдаа commit-оор
хадгалсан нь засварын шалтгааныг дараа нь шалгахад ойлгомжтой түүх үүсгэв. Цаашдын курсын
төслүүдэд feature branch, мөрөн дээрх review, required CI check гэсэн энэ урсгалыг хэрэглэнэ.

## Ажиллуулах

```bash
mvn -B verify
```

CI дарааллаар Checkstyle, JUnit/Surefire, JaCoCo 80%-ийн хаалгыг шалгана.

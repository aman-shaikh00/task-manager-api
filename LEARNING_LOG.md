## Day 3 — Phase 0: IntelliJ + First Maven Project
- Installed IntelliJ IDEA Community Edition.
- Set up `pom.xml` and Maven standard folder structure: `src/main/java/com/aman/taskmanager/...`
- Created `Task.java` (basic model — will expand in Phase 1).
- Created `Main.java` — prints tasks + completion status.
- Ran `Main.java` in IntelliJ — output verified.
- Pushed project to GitHub. Verified: `pom.xml` and `src/` visible; `.idea/` excluded.

**English recording:** `day-03-intellij.m4a` (90 sec explaining IntelliJ + Maven + first class).

**Grammar fixes:**
1. [wrong] → [corrected]
2. [wrong] → [corrected]

**New words:**
- IDE, IntelliJ IDEA, pom.xml, groupId, artifactId, Maven folder structure, source root, test root, package

**Next:** Module 0.4 — Basic Git workflows (branches, pull requests) + Phase 0 final review.


## Day 4 — Phase 0: Branches & Pull Requests

- Learned branch concepts: independent lines of commits, merged via PR.
- Created feature branch: `feature/add-priority-enum`.
- Added `Priority` enum (LOW, MEDIUM, HIGH) — pure Java, no dependencies.
- Updated `Task` to include `priority` field with backward-compatible constructors.
- Ran `Main.main()` in IntelliJ — output confirmed priority appears in `toString`.
- Pushed branch: `git push -u origin feature/add-priority-enum`.
- Opened PR #1: "feat: add Priority enum and attach to Task".
- Self-reviewed the diff and left one comment.
- Merged via **Squash and merge** (one clean commit on `main`).
- Deleted remote branch (GitHub) + local branch (`git branch -d`).
- Pulled main locally → confirmed merge.

**English recording:** `day-04-branches.m4a` (90 sec explaining branch + PR workflow).
**Grammar fixes:**
1. [wrong] → [corrected]
2. [wrong] → [corrected]

**New words:**
- branch, checkout, feature branch, pull request, diff, merge, squash, review, base branch, compare branch, merge commit

**Next:** Phase 0 wrap-up + Phase 1 (Core Java deep dive).







## Day 5 — Phase 0: Git Power Commands & Self-Test

**New commands learned:**

- `git diff` — see unstaged changes
- `git diff --staged` — see staged changes (what will be committed)
- `git stash` — park in-progress work
- `git stash pop` — recover stashed work
- `git restore <file>` — discard unstaged changes
- `git revert <hash>` — undo a commit safely (creates a counter-commit)
- `git log --oneline --graph --all` — visual branch history
- `git log --author="name"` — commits by author
- `git log -S "search-string"` — find commits where code changed
- `git log --follow <file>` — history of a file across renames

**Key insight:** `git reset` deletes history; `git revert` adds to history. Use `revert` on pushed commits. Always.

**Retrospective (Phase 0):**

What worked well:
1. Daily English recordings — 5 recordings already, voice confidence improving
2. Committing every day — GitHub repo has 6+ commits in 5 days
3. The step-by-step format prevented me from skipping fundamentals

What was hard:
1. [Your honest answer — e.g., "IntelliJ Maven integration confused me at first"]
2. [Your honest answer — e.g., "Remembering to check `git status` before commit"]

What I'd change for Phase 1:
1. [Your answer — e.g., "Set a 2-hour focused block per day without phone"]
2. [Your answer — e.g., "Write down every new word in a vocab file"]

**Next:** Phase 1 — Core Java Deep Dive (OOP, Collections, Exceptions, Streams, Records, Generics).




## Day 7 — Phase 1, Module 1.2: Polymorphism

**Concepts:**
- Compile-time polymorphism — method overloading (different params, same name)
- Runtime polymorphism — method overriding (dynamic dispatch)
- Overloading rules: params differ; return type alone NOT enough
- Overriding rules: same signature, covariant returns, wider access, narrower exceptions, @Override
- Dynamic dispatch: compile against reference, run against object
- `instanceof` chain = smell — indicates missing polymorphism
- Polymorphic collection — the killer use case: `List<Notifier>` handles all subtypes

**Built:**
- `Notifier` interface + `ConsoleNotifier`, `LoggingNotifier`, `EmailNotifierStub`
- `TaskFormatter` with 4 overloads
- Demonstrated extension without modification — added 3rd notifier, loop unchanged
- Saw reference-vs-object trap: `Notifier n = new LoggingNotifier(); n.notify...` → LoggingNotifier's implementation runs
- Built a temporary instanceof chain — observed it, deleted it as bad practice

**English recording:** `day-07-polymorphism.m4a`
**Grammar fixes:**
1. [wrong] → [corrected]
2. [wrong] → [corrected]

**New vocabulary:**
polymorphism, compile-time polymorphism, method overloading, runtime polymorphism,
method overriding, dynamic dispatch, virtual method table, covariant return type,
instanceof, polymorphic collection, extension without modification, Open-Closed Principle

**Next:** Module 1.3 — Abstraction: Interfaces vs Abstract Classes.




### Decision Analysis — Interfaces vs Abstract Classes in task-manager-api

| Type | Kind | Why chosen | Interview defense |
|------|------|-----------|-------------------|
| `Identifiable` | Interface | Pure contract — "anything with an ID" | No state needed; capabilities can be added to any class; allows multiple inheritance of type |
| `Notifier` | Interface | Pure contract — "can notify" | Different notification mechanisms can be added without coupling; capability-based |
| `BaseEntity` | Abstract class | Shared state (`id`, `createdAt`) + constructor validation | Instance state is required; can't be an interface because interfaces can't hold state; single inheritance is fine since all entities share id + createdAt |
| `Task` | Concrete class | Extends `BaseEntity`, gets contract for free | Real entity, instantiable |

**Rule I'm applying:** "Can-do" capabilities → interface. "Is-a" identity + shared state → abstract class.









## Day 6 — Phase 1, Module 1.1: Encapsulation & Inheritance

**Concepts:**
- Encapsulation = private fields + validation + invariants preserved
- Bad encapsulation = private + dumb getters/setters (equivalent to public)
- Access modifier matrix: private / package-private / protected / public
- Inheritance = "is-a" relationship, not code reuse
- Constructor chaining: super() runs before child initializes
- Method overriding rules: covariant returns, narrower exceptions only, @Override
- final classes/methods — security + lock behavior
- LSP violation preview: Square extends Rectangle — classic trap
- Composition vs inheritance preview: has-a vs is-a

**Built:**
- `BaseEntity` abstract class (id, createdAt) — real inheritance in the project
- `Task` refactored to extend `BaseEntity` — getId() and getCreatedAt() inherited
- `setTitle` validation — invariant enforcement
- Shape/Rectangle/Square LSP demo — ran, observed violation, fixed by siblings, deleted

**English recording:** `day-06-encapsulation-inheritance.m4a`
**Grammar fixes:**
1. [wrong] → [corrected]
2. [wrong] → [corrected]

**New vocabulary:**
invariant, validation, encapsulation, access modifier, inheritance, is-a relationship,
superclass, subclass, constructor chaining, method overriding, covariant return type,
final class, final method, LSP, Liskov Substitution Principle, composition, has-a relationship

**Next:** Module 1.2 — Polymorphism Deep Dive.

Tried inheritance for Tag + Recurrence — needed 4 subclasses for 3 combinations. Adding one more feature doubles the subclasses. This does not scale.




## Day 9 — Phase 1, Module 1.4: Composition over Inheritance

**Concepts:**
- IS-A vs HAS-A relationship
- Class explosion — n features → up to 2^n subclass combinations
- Composition via fields + delegation
- GoF "Favor composition over inheritance" — why (coupling, runtime flexibility, LSP safety)
- Fragile base class problem
- Strategy pattern preview — swap behavior at runtime
- Value objects — immutable, equals/hashCode based on content (not identity)
- When inheritance IS right — genuine IS-A + designed-for-subclassing + LSP holds

**Built:**
- `Tag` value object — `final` class, `equals`/`hashCode` on name, constructor validation + normalization
- `Task` has-a `List<Tag>` — composition in action
- `addTag`, `removeTag`, `hasTag` — encapsulated mutation via API
- `getTags()` returns `unmodifiableList` — read-only external access
- Class explosion demo: `TaggedTask`, `RecurringTask`, `TaggedRecurringTask` — built, ran, deleted
- Verified: equals/hashCode working (MEETING == meeting deduped), removeTag matching, encapsulation blocking

**Key insight:** `Task extends BaseEntity` is correct inheritance (IS-A). `Task has-a List<Tag>` is correct composition (HAS-A). Both live in the same class — no contradiction.

**English recording:** `day-09-composition.m4a`
**Grammar fixes:**
1. [wrong] → [corrected]
2. [wrong] → [corrected]

**New vocabulary:**
composition, has-a relationship, is-a relationship, delegation, class explosion,
fragile base class, value object, entity, immutable, unmodifiableList,
equals/hashCode contract, GoF, favor composition over inheritance,
strategy pattern, runtime flexibility

**Next:** Module 1.5 — `Object` methods: `equals`, `hashCode`, `toString`.







## Day 10 — Phase 1, Module 1.5: Object methods (equals, hashCode, toString)

**Concepts:**
- Every class extends Object implicitly — 3 methods critical: equals, hashCode, toString
- equals contract: reflexive, symmetric, transitive, consistent, null-safe
- hashCode contract: equal objects → equal hashCodes (REQUIRED); consistent; unequal may collide
- Overriding equals WITHOUT hashCode → silent HashMap/HashSet bugs (stored but not found)
- Entity equality = id-based; value object equality = content-based (DDD)
- Subclasses must NOT override entity equals — breaks symmetry
- Objects.equals + Objects.hash — null-safe helpers; 31-based hash internally
- toString: for debugging, not for security — never include passwords
- Bad hashCode = correct but slow; missing hashCode = wrong silently

**Built / Fixed:**
- **Bug reproduced:** two Task(1L, "Buy milk") were not equal — HashSet stored both, HashMap.get returned null
- **Fix:** `BaseEntity.equals` (id-based) + `hashCode` (Objects.hash(id)); Task inherits
- Subclasses do NOT override equals — documented in Javadoc
- Entity vs Value contrast verified: Task(1L, "x") == Task(1L, "y") [entity], Tag("meeting") == Tag("meeting") [value]
- toString audited for Task + Tag; System.out.println uses toString implicitly
- hashCode collision demo: 5000 items with constant hash = ~100x slower insert; correctness preserved

**English recording:** `day-10-object-methods.m4a`
**Grammar fixes:**
1. [wrong] → [corrected]
2. [wrong] → [corrected]

**New vocabulary:**
equals contract, hashCode contract, reflexive, symmetric, transitive, null-safe,
entity equality, value object equality, DDD, identity vs content,
Objects.equals, Objects.hash, hash collision, bucket, silent bug,
toString, JavaDoc, Hibernate, JPA

**Next:** Module 1.6 — Collections Deep Dive (List, Set, Map).



Benchmarked List.contains vs Set.contains on 10,000 Tags. List was ~100× slower. Same correctness, but Set is O(1) vs List O(n).

HashSet order is unpredictable — based on hashCode values. Even inserting the same order, iteration order can vary across JVM runs (though deterministic for a given set of hashes)

LinkedHashSet preserves insertion order — reliable

TreeSet (no comparator) = natural order — String implements Comparable (alphabetical)

TreeSet (Comparator.reverseOrder()) = custom order — comparator wins






## Day 11 — Phase 1, Module 1.6: Collections Deep Dive

**Concepts:**
- Collections hierarchy: Iterable → Collection → (List | Set | Queue); Map is separate, not a Collection
- List vs Set vs Map — decision by 3 questions: index access? dedupe? key→value?
- ArrayList: resizable array. get(i) O(1), add(end) amortized O(1), add(middle) O(n)
- LinkedList: doubly-linked. get(i) O(n), addFirst/removeFirst O(1). Rarely preferred due to cache locality
- HashSet: hash-based, no order, O(1) membership. Uses equals+hashCode
- LinkedHashSet: insertion order, slightly slower than HashSet
- TreeSet: sorted, O(log n). Requires Comparable or Comparator. Dedupe by compare==0, NOT equals!
- HashMap: bucket array + linked-list/tree chain. Default 16, load 0.75, treeify at 8 per bucket
- LinkedHashMap: insertion order OR access-order (LRU cache via `new LinkedHashMap<>(16, 0.75f, true)`)
- TreeMap: sorted by key
- Map methods: getOrDefault, putIfAbsent, computeIfAbsent, merge — **computeIfAbsent is king**
- Defaults: List→ArrayList, Set→HashSet (or LinkedHashSet), Map→HashMap, Queue→ArrayDeque
- Never use: Vector, Stack, Hashtable — legacy

**Built:**
- **Benchmarked** List.contains vs Set.contains on 10,000 Tags — List was ~100x slower
- **Refactored Task.tags: List<Tag> → LinkedHashSet<Tag>**
    - addTag simplified: Set.add() handles dedupe automatically
    - getTags returns unmodifiable Set — external callers can't mutate
- Demoed HashSet vs LinkedHashSet vs TreeSet ordering — all 3 side by side
- TreeSet<Tag> with `Comparator.comparing(Tag::getName)` — alphabetical sort works
- Map methods demo — grouping by first letter via computeIfAbsent
- Playground deleted before commit

**Key insight:** Tags are semantically a set — switching from List to Set wasn't just performance. It was **correctness** — no more manual dedupe; the invariant is enforced by the data structure.

**English recording:** `day-11-collections.m4a`
**Grammar fixes:**
1. [wrong] → [corrected]
2. [wrong] → [corrected]

**New vocabulary:**
List, Set, Map, Queue, Collection, Iterable, ArrayList, LinkedList, HashSet,
LinkedHashSet, TreeSet, HashMap, LinkedHashMap, TreeMap, ConcurrentHashMap,
capacity, load factor, bucket, hash collision, treeification, amd-oritised,
amortized, cache locality, natural ordering, Comparator, Comparable, LRU cache,
computeIfAbsent, getOrDefault, putIfAbsent, merge, unmodifiableSet

**Next:** Module 1.7 — HashMap Internals (deep dive into buckets, collisions, treeification).










## Day 12 — Phase 1, Module 1.7: HashMap Internals Deep Dive

**Concepts:**
- HashMap = bucket array + linked list chains (or red-black trees)
- `hash(key) = key == null ? 0 : hashCode ^ (hashCode >>> 16)` — Java 8 bit-mixing
- `index = hash & (capacity - 1)` — power-of-2 trick = modulo but faster
- Collision → chain via linked list
- Treeification: bucket ≥ 8 → red-black tree → O(n) → O(log n)
- Resize at 75% load factor (capacity × 0.75) — double capacity, rehash all
- Load factor trade-off: lower = faster, more memory; higher = slower, less memory
- equals() picks key within bucket, hashCode() picks bucket — both required
- Null key supported (one) → hash 0 → bucket 0
- Null value supported → get returns null → use containsKey to disambiguate
- Fail-fast iterators — ConcurrentModificationException on mutation during iteration
- Default: capacity 16, load factor 0.75, treeify at 8, untreeify at 6

**Built:**
- **`SimpleMap<K, V>`** — ~150-line educational HashMap from scratch
- All 7 test groups passing in `main()`
- Bit-mixing hash, chaining, resize with rehash, null key support
- Collision attack benchmark: SimpleMap ~20-50× slower than java.util.HashMap (no treeification)
- This is the demo that proves WHY treeification exists

**Interview readiness:**
- Every HashMap interview question I can now answer with "I implemented it myself — here's the code"
- Can draw the bucket array / chain structure on whiteboard
- Can trace a put() and get() step by step
- Can explain why power-of-2 capacity matters
- Can explain load factor trade-offs
- Can explain why treeification was added in Java 8

**English recording:** `day-12-hashmap-internals.m4a`
**Grammar fixes:**
1. [wrong] → [corrected]
2. [wrong] → [corrected]

**New vocabulary:**
bucket, chaining, collision, hash function, bit-mixing, hash collision attack,
load factor, threshold, resize, rehash, treeification, red-black tree,
fail-fast iterator, ConcurrentModificationException, modCount,
power-of-2 capacity, null key, containsKey disambiguation,
amortized complexity, worst-case complexity

**Next:** Module 1.8 — Java Records.






## Day 13 — Phase 1, Module 1.8: Java Records (Java 16+)

**Concepts:**
- Record = transparent immutable data carrier
- Components declared in header — compiler generates constructor, accessors, equals, hashCode, toString
- Accessor naming: `id()` not `getId()` — no get prefix (record is data, not JavaBean)
- Compact constructor — validation/normalization without repeating params; compiler inserts field assignments
- Records implicitly `final` — cannot be extended
- Records implicitly extend `java.lang.Record` — cannot extend any other class (including BaseEntity)
- Records CAN implement interfaces — interfaces contribute contract, not state
- Records are ideal for value objects (DTOs, summaries) — content-based equality
- Entities (Task) cannot be records — mutable state, id-based equality, extends BaseEntity
- Older JavaBeans-style libraries (older JPA) may break — modern Spring Boot 3 + Jackson handle records fine
- Records don't work with JPA entities — no-arg constructor + mutability needed

**Built:**
- `TaskSummary` record — id, title, priority, completed, tags
- Compact constructor: validation (null id, blank title) + normalization (null priority → MEDIUM, null tags → empty Set)
- `from(Task)` factory method
- `implements Identifiable` — record can add `getId()` alongside `id()`
- Verified in HashSet (dedupe by content) and HashMap (lookup by content)
- Verified compact constructor rejection + normalization

**Key insight:** `Task` (entity) and `TaskSummary` (record) live side by side — different equality semantics. Task: id-based. TaskSummary: content-based. Both correct because they're different types.

**English recording:** `day-13-records.m4a`
**Grammar fixes:**
1. [wrong] → [corrected]
2. [wrong] → [corrected]

**New vocabulary:**
record, component, accessor, compact constructor, canonical constructor,
data carrier, value object, immutability, transparency,
JavaBean convention, no-arg constructor, `java.lang.Record`,
implicitly final, subclassing, DTO, JavaPoet, boilerplate

**Next:** Module 1.9 — Generics — `<T>`, wildcards, bounded types.









## Day 14 — Phase 1, Module 1.9: Generics

**Concepts:**
- Generics move type checking from runtime to compile time
- Generic class: type parameters in header — `class Box<T>`, `class SimpleMap<K, V>`
- Generic method: type parameter before return type — `<T> T identity(T x)`
- Bounded type parameters: `<T extends Comparable<T>>`, `<T extends Number>` — restricts T so you can call type-specific methods
- Wildcards: `?`, `? extends T`, `? super T` — unknown type with constraints
- PECS: Producer Extends, Consumer Super
  - `? extends T` — read only, can't add (except null)
  - `? super T` — write only, reads return Object
  - Use type param when T appears multiple times; use wildcard when it appears once
- Type erasure: generics erased at compile time — `List<String>` becomes `List`
  - No `new T()`, no `instanceof List<String>`, no generic array creation
  - Reason: backward compatibility — generics didn't break existing bytecode
- Raw types: use generic class without type params — disables type safety — never use
- `@SuppressWarnings("unchecked")` — needed for generic array creation (SimpleMap's `new Node[]`)

**Built:**
- `Pair<A, B>` generic record — two type parameters, `first()` and `second()` accessors
- `CollectionUtils` — generic `filter`, `map`, `max` (bounded), `sum` (bounded), `copy` (PECS), `sumWildcard` (wildcard)
- Verified type erasure: `List<String>.getClass() == List<Integer>.getClass()` → true
- Saw raw type ClassCastException — commented out

**Key insight:** `SimpleMap<K, V>` was already generic — now I understand exactly what that means. `JpaRepository<Task, Long>` in Phase 3 will be readable immediately.

**English recording:** `day-14-generics.m4a`
**Grammar fixes:**
1. [wrong] → [corrected]
2. [wrong] → [corrected]

**New vocabulary:**
generics, type parameter, type argument, type safety, compile-time check,
generic class, generic method, bounded type parameter, upper bound,
wildcard, `? extends`, `? super`, PECS, Producer Extends Consumer Super,
type erasure, raw type, unchecked warning, `@SuppressWarnings`,
covariant, contravariant, `Comparable`, `Number`, type inference

**Next:** Module 1.10 — Exceptions — Checked vs Unchecked, Custom Exceptions.





## What
- Added base `TaskManagerException` (extends RuntimeException)
- Added 3 domain subclasses:
  - `ResourceNotFoundException` — carries resourceName + resourceId (maps to 404)
  - `ValidationException` — carries field name (maps to 400)
  - `BusinessException` — for rule violations (maps to 409)
- Refactored all `IllegalArgumentException` usages in Task, BaseEntity, Tag, TaskSummary → ValidationException
- `Task.markCompleted()` now guards against double-completion (BusinessException)
- Added `Task.validateTitle()` private helper — logic no longer duplicated
- Demonstrated try-with-resources via throwaway `ResourceHolder` (deleted)
- Demonstrated exception chaining — wrapped IOException as cause of TaskManagerException
- Documented 7 exception anti-patterns in learning log

## Why
- Domain exceptions communicate intent — `TaskNotFoundException` says more than `IllegalArgumentException("not found")`
- Structured data in exceptions (field, resourceId) — useful for API responses in Phase 3
- Unchecked (RuntimeException) — Spring @ExceptionHandler works seamlessly
- Preserving cause — `new Exception(message, cause)` keeps full stack trace for debugging

## How
- Base class `TaskManagerException extends RuntimeException`
- 3 subclasses with domain-specific fields + formatted messages
- Task constructors/setters call `validateTitle()` which throws `ValidationException`
- `markCompleted()` checks `if (completed) throw new BusinessException`
- Exception chaining in demo — `new TaskManagerException(msg, originalIOException)`

## Testing
- `Main.main()` verified all 4 exception types caught with structured data
- Hierarchical catch — `catch (TaskManagerException e)` catches ValidationException
- `getField()`, `getResourceId()` return correct structured data
- Chaining demo — `e.getCause()` returns original IOException
- try-with-resources — close() runs even on exception; multiple resources close in reverse







## Day 16 — Phase 1, Module 1.11: Streams API

**Concepts:**
- Stream = pipeline, not data structure; source → intermediate → terminal
- Lazy evaluation: intermediate ops don't run until terminal op
- Stream is single-use — after terminal, closed
- filter (Predicate), map (Function), flatMap (nested flatten)
- distinct, sorted(Comparator), limit, skip, peek (debug only)
- collect + Collectors: toList, toSet, toMap, groupingBy, partitioningBy,
  joining, counting, mapping downstream
- reduce: fold to one value; with identity vs without (Optional)
- Short-circuit: anyMatch, findFirst, limit
- Primitive streams: mapToInt, sum, average — avoid boxing
- Method references: Task::getTitle, TaskSummary::from
- Parallel streams: caution — overhead, shared state issues
- Streams vs Collections: storage vs computation; eager vs lazy; mutable vs immutable; reusable vs single-use

**Built:**
- `TaskAnalytics` utility — 14 methods using streams
  - filter, map, flatMap, groupingBy, partitioningBy, joining, counting,
    mapping downstream, reduce, anyMatch, findFirst, toMap
- Main demos:
  - Lazy evaluation (peek shows filter runs only on terminal)
  - Short-circuit (anyMatch stops at first HIGH task)
  - flatMap (all tags across all tasks)
  - reduce (total title length)

**Key insight:** `flatMap` turns `Stream<Set<Tag>>` into `Stream<Tag>`. Without it, you'd have nested loops. With it, one line.

**English recording:** `day-16-streams.m4a`
**Grammar fixes:**
1. [wrong] → [corrected]
2. [wrong] → [corrected]

**New vocabulary:**
Stream, pipeline, source, intermediate operation, terminal operation,
lazy evaluation, short-circuit, filter, map, flatMap, distinct, sorted,
limit, skip, peek, collect, Collectors, toList, toSet, toMap, groupingBy,
partitioningBy, joining, counting, mapping, reduce, identity,
anyMatch, allMatch, noneMatch, findFirst, findAny, Optional,
mapToInt, IntStream, boxing, method reference, parallel stream,
single-use, eager vs lazy

**Next:** Module 1.12 — Lambdas and Functional Interfaces.









## Day 17 — Phase 1, Module 1.12: Lambdas & Functional Interfaces

**Concepts:**
- Functional interface = exactly one abstract method (default + static don't count)
- `@FunctionalInterface` — compiler check
- Lambda syntax: `(params) -> body` — 5 forms depending on params/body
- 5 core functional interfaces:
  - Function<T, R> — `R apply(T)` — transform
  - Predicate<T> — `boolean test(T)` — test
  - Consumer<T> — `void accept(T)` — side effect
  - Supplier<T> — `T get()` — produce
  - BiFunction<T, U, R> — `R apply(T, U)` — two inputs
- Primitive specializations: IntFunction, ToIntFunction, IntPredicate, UnaryOperator, BinaryOperator
- Method references — 4 types:
  1. Static — `Integer::parseInt`
  2. Instance on object — `System.out::println`
  3. Instance on parameter — `Task::getTitle`
  4. Constructor — `Task::new`
- Effectively final rule — captured locals must not be reassigned
- Lambda `this` = enclosing instance's this (unlike anonymous classes)
- Composition: `Predicate.and/or/negate`, `Function.andThen/compose`
- Lambdas enable Strategy, Factory, Template Method without classes
- `invokedynamic` — lambdas under the hood, not anonymous classes

**Built:**
- `PriorityStrategy` — `@FunctionalInterface`, `calculate(Task)` + `combineWith` default
- `TaskPriorityService` — applies strategies + Streams (`groupingBy(strategy::calculate)`)
- Demo in `Main.java`:
  - 5 core functional interfaces (Function/Predicate/Consumer/Supplier/BiFunction)
  - 3 primitive specializations (ToIntFunction, UnaryOperator, BinaryOperator)
  - 3 strategies as lambdas — keyword, length, always-high — **zero classes**
  - `combineWith` — composes two strategies
  - All 4 method reference types
  - Effectively-final — compile error reproduced + fix (captured value)
  - Predicate composition — named pieces readable

**Key insight:** Strategy pattern used to need 3 classes (one per strategy). Now 3 lambdas. `combineWith` composes strategies. This is why functional interfaces exist — to make patterns lightweight.

**English recording:** `day-17-lambdas.m4a`
**Grammar fixes:**
1. [wrong] → [corrected]
2. [wrong] → [corrected]

**New vocabulary:**
lambda, functional interface, `@FunctionalInterface`,
Function, Predicate, Consumer, Supplier, BiFunction,
IntFunction, ToIntFunction, UnaryOperator, BinaryOperator,
method reference, static method ref, instance method ref, constructor ref,
effectively final, closure, lexical scope, `this` in lambda,
composition, andThen, compose, and/or/negate,
Strategy pattern, `invokedynamic`

**Next:** Module 1.13 — `Optional` — when and when NOT to use.